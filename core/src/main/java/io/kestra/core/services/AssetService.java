package io.kestra.core.services;

import io.kestra.core.models.assets.Asset;
import io.kestra.core.models.assets.AssetIdentifier;
import io.kestra.core.models.assets.AssetUser;
import io.kestra.core.queues.QueueException;
import jakarta.inject.Named;
import jakarta.inject.Singleton;

import java.util.Collections;
import java.util.List;

@Singleton
public class AssetService {
    public void asyncUpsert(AssetUser assetUser, Asset asset) throws QueueException {
        // No-op
    }

    public void assetLineage(AssetUser assetUser, List<AssetIdentifier> inputs, List<AssetIdentifier> outputs) throws QueueException {
        // No-op
    }

    public List<Runnable> eventListeners(Class<?> queueType) {
        return Collections.emptyList();
    }
}
