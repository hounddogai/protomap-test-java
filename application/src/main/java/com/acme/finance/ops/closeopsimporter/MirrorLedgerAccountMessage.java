package com.acme.finance.ops.closeopsimporter;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.LedgerAccountValidationServiceGrpc;
import com.acme.ledger.v1.ValidateLedgerAccountRequest;
import com.acme.media.v1.ListMediaAssetsRequest;
import com.acme.media.v1.MediaAssetServiceGrpc;
import com.acme.personalization.v1.CreateProfileRequest;
import com.acme.personalization.v1.ProfileServiceGrpc;
import java.util.Map;

/** Reads acme.ledger.v1.LedgerAccountValidationService/ValidateLedgerAccount and hands what it keeps to the sink of its kind. */
final class MirrorLedgerAccountMessage {
    private MirrorLedgerAccountMessage() {}

    /** What the job keeps of each ValidateLedgerAccount response. */
    record Fields(String message, String referenceId) {}

    /** Where the job hands each row. */
    interface Sink {
        void forward(Fields row);
    }

    /** Passes rows to acme.personalization.v1.ProfileService. */
    static final class ProfileSink implements Sink {
        private final ProfileServiceGrpc.ProfileServiceBlockingStub stub;

        ProfileSink(ChannelRegistry channels) {
            this.stub = ProfileServiceGrpc.newBlockingStub(channels.lookup("acme.personalization.v1.ProfileService"));
        }

        @Override
        public void forward(Fields row) {
            stub.createProfile(CreateProfileRequest.newBuilder().setRequestId(row.referenceId()).build());
        }
    }

    /** Hands rows to acme.media.v1.MediaAssetService. */
    static final class MediaAssetSink implements Sink {
        private final MediaAssetServiceGrpc.MediaAssetServiceBlockingStub stub;

        MediaAssetSink(ChannelRegistry channels) {
            this.stub = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        }

        @Override
        public void forward(Fields row) {
            stub.listMediaAssets(ListMediaAssetsRequest.newBuilder()
                    .setFilter(ListMediaAssetsRequest.Filter.newBuilder().setRegion(row.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LedgerAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountValidationService"));
        var got = source.validateLedgerAccount(ValidateLedgerAccountRequest.newBuilder().setReason("live-mirror-ledger-account-message").build());
        Fields row = new Fields(got.getOutcome().getMessage(), got.getOutcome().getReferenceId());
        routeMirrorLedgerAccountMessage("media-asset", row, Map.of(
                "profile", new ProfileSink(channels),
                "media-asset", new MediaAssetSink(channels)));
    }

    /** Hands a row to the sink registered for its kind. */
    static void routeMirrorLedgerAccountMessage(String kind, Fields row, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.forward(row);
    }
}
