package com.acme.finance.ops.closeopsimporter;

import com.acme.finance.platform.ChannelRegistry;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

/** Command closeops-importer runs closeops's importer jobs: each reads one service's records and hands them on. */
public final class CloseopsImporter {
    private CloseopsImporter() {}

    public static void main(String[] args) {
        String target = System.getenv().getOrDefault("ACME_MESH", "localhost:15001");
        ManagedChannel mesh = ManagedChannelBuilder.forTarget(target).usePlaintext().build();
        ChannelRegistry channels = ChannelRegistry.fixed(mesh);
        int failed = 0;
        try {
            try {
                SettlePendingReceiptsToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle pending receipts token failed: " + failure.getMessage());
            }
            try {
                ExportPayRunsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export pay runs status failed: " + failure.getMessage());
            }
            try {
                ExportBankTransfersToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export bank transfers token failed: " + failure.getMessage());
            }
            try {
                HandOffBudgetLineReportNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off budget line report number failed: " + failure.getMessage());
            }
            try {
                ForwardAssetTransferApprovalStatusNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward asset transfer approval status number failed: " + failure.getMessage());
            }
            try {
                MirrorAuditEventsId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror audit events id failed: " + failure.getMessage());
            }
            try {
                PushDeductionMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("push deduction message failed: " + failure.getMessage());
            }
            try {
                MirrorLedgerAccountMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror ledger account message failed: " + failure.getMessage());
            }
            try {
                SyncCreditNoteRatesMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync credit note rates message failed: " + failure.getMessage());
            }
            try {
                MirrorPayRunId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror pay run id failed: " + failure.getMessage());
            }
            try {
                SyncCryptoKeysToken.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("sync crypto keys token failed: " + failure.getMessage());
            }
            try {
                SettleNotificationStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle notification status failed: " + failure.getMessage());
            }
            try {
                CopyPendingDisposalsStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy pending disposals status failed: " + failure.getMessage());
            }
            try {
                CopyUnderwritingId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy underwriting id failed: " + failure.getMessage());
            }
            try {
                SettleFxHedgeRulesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle fx hedge rules id failed: " + failure.getMessage());
            }
            try {
                CarryGetAnomaliesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("carry get anomalies id failed: " + failure.getMessage());
            }
            try {
                RelayInvoiceBatchApprovalMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay invoice batch approval message failed: " + failure.getMessage());
            }
            try {
                HandOffVenueName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off venue name failed: " + failure.getMessage());
            }
            try {
                ExportDepreciationsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export depreciations message failed: " + failure.getMessage());
            }
            try {
                ExportRateLimitsName.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export rate limits name failed: " + failure.getMessage());
            }
            try {
                ForwardRiskRegisterEligibilityStatus.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward risk register eligibility status failed: " + failure.getMessage());
            }
            try {
                CopyReturnRequestsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("copy return requests message failed: " + failure.getMessage());
            }
            try {
                ExportLoanApplicationRatesId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("export loan application rates id failed: " + failure.getMessage());
            }
            try {
                MirrorDepreciationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("mirror depreciation message failed: " + failure.getMessage());
            }
            try {
                RelayPaymentPromiseApprovalId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay payment promise approval id failed: " + failure.getMessage());
            }
            try {
                SettleMileageClaimEligibilityNotes.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("settle mileage claim eligibility notes failed: " + failure.getMessage());
            }
            try {
                RelayPayStubId.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("relay pay stub id failed: " + failure.getMessage());
            }
            try {
                BackfillJobOpeningsMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("backfill job openings message failed: " + failure.getMessage());
            }
            try {
                HandOffExpenseReportNumber.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("hand off expense report number failed: " + failure.getMessage());
            }
            try {
                ForwardObligationMessage.run(channels);
            } catch (RuntimeException failure) {
                failed++;
                System.err.println("forward obligation message failed: " + failure.getMessage());
            }
        } finally {
            mesh.shutdown();
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
