package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.AssetTransferSyncServiceGrpc;
import com.acme.assets.v1.SyncAssetTransfersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.ApproveLoanRequest;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.licensing.v1.GetSoftwareLicenseRequest;
import com.acme.licensing.v1.SoftwareLicenseServiceGrpc;
import com.acme.treasury.v1.CashPositionLifecycleServiceGrpc;
import com.acme.treasury.v1.ReinstateCashPositionRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.lending.v1.LoanApprovalService/ApproveLoan and hands what it keeps to the destination of its kind. */
final class SyncLoanMessage {
    private SyncLoanMessage() {}

    /** What the job keeps of each ApproveLoan response. */
    record Extract(String message, String currencyCode, String status) {}

    /** Where the job hands each item. */
    interface Destination {
        void forward(Extract item);
    }

    /** Sends items to acme.treasury.v1.CashPositionLifecycleService. */
    static final class CashPositionLifecycleDestination implements Destination {
        private final CashPositionLifecycleServiceGrpc.CashPositionLifecycleServiceBlockingStub stub;

        CashPositionLifecycleDestination(ChannelRegistry channels) {
            this.stub = CashPositionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionLifecycleService"));
        }

        @Override
        public void forward(Extract item) {
            stub.reinstateCashPosition(ReinstateCashPositionRequest.newBuilder()
                    .setCashPositionId(item.message())
                    .setReason(item.status())
                    .setDetails(ReinstateCashPositionRequest.Details.newBuilder().setReasonCode(item.currencyCode()))
                    .build());
        }
    }

    /** Hands items to acme.assets.v1.AssetTransferSyncService. */
    static final class AssetTransferSyncDestination implements Destination {
        private final AssetTransferSyncServiceGrpc.AssetTransferSyncServiceBlockingStub stub;

        AssetTransferSyncDestination(ChannelRegistry channels) {
            this.stub = AssetTransferSyncServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferSyncService"));
        }

        @Override
        public void forward(Extract item) {
            stub.syncAssetTransfers(SyncAssetTransfersRequest.newBuilder()
                    .setAssetTransferId(item.message())
                    .build());
        }
    }

    /** Writes items to acme.licensing.v1.SoftwareLicenseService. */
    static final class SoftwareLicenseDestination implements Destination {
        private final SoftwareLicenseServiceGrpc.SoftwareLicenseServiceBlockingStub stub;

        SoftwareLicenseDestination(ChannelRegistry channels) {
            this.stub = SoftwareLicenseServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseService"));
        }

        @Override
        public void forward(Extract item) {
            stub.getSoftwareLicense(GetSoftwareLicenseRequest.newBuilder()
                    .setSoftwareLicenseId(item.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        var reply = upstream.approveLoan(ApproveLoanRequest.newBuilder().setReason("current-sync-loan-message").build());
        Extract item = new Extract(
                reply.getOutcome().getMessage(),
                Text.normalize(reply.getLoan().getCurrencyCode()),
                reply.getResult().getStatus());
        Map<String, Supplier<Destination>> factories = Map.of(
                "cash-position-lifecycle", () -> new CashPositionLifecycleDestination(channels),
                "asset-transfer-sync", () -> new AssetTransferSyncDestination(channels),
                "software-license", () -> new SoftwareLicenseDestination(channels));
        factories.get("cash-position-lifecycle").get().forward(item);
    }
}
