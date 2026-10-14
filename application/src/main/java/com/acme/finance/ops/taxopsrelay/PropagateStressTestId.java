package com.acme.finance.ops.taxopsrelay;

import com.acme.certificates.v1.Certificate;
import com.acme.certificates.v1.CertificateCalculationServiceGrpc;
import com.acme.certificates.v1.CompareCertificateOptionsRequest;
import com.acme.expenses.v1.CountExpenseReportsRequest;
import com.acme.expenses.v1.ExpenseReportQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.PostingBatchAdminServiceGrpc;
import com.acme.ledger.v1.RestorePostingBatchRequest;
import com.acme.procurement.v1.GoodsReceipt;
import com.acme.procurement.v1.GoodsReceiptValidationServiceGrpc;
import com.acme.procurement.v1.ScoreGoodsReceiptRequest;
import com.acme.risk.v1.PreviewStressTestRequest;
import com.acme.risk.v1.StressTestValidationServiceGrpc;
import java.util.Map;

/** Reads acme.risk.v1.StressTestValidationService/PreviewStressTest and hands what it keeps to the writer of its kind. */
final class PropagateStressTestId {
    private PropagateStressTestId() {}

    /** What the job keeps of each PreviewStressTest response. */
    record Entry(String stressTestId, String message) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Entry row);
    }

    /** Hands rows to acme.expenses.v1.ExpenseReportQueryService. */
    static final class ExpenseReportQueryWriter implements Writer {
        private final ExpenseReportQueryServiceGrpc.ExpenseReportQueryServiceBlockingStub stub;

        ExpenseReportQueryWriter(ChannelRegistry channels) {
            this.stub = ExpenseReportQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportQueryService"));
        }

        @Override
        public void apply(Entry row) {
            stub.countExpenseReports(CountExpenseReportsRequest.newBuilder()
                    .setFilter(CountExpenseReportsRequest.Filter.newBuilder().setQuery(row.stressTestId()))
                    .build());
        }
    }

    /** Writes rows to acme.procurement.v1.GoodsReceiptValidationService. */
    static final class GoodsReceiptValidationWriter implements Writer {
        private final GoodsReceiptValidationServiceGrpc.GoodsReceiptValidationServiceBlockingStub stub;

        GoodsReceiptValidationWriter(ChannelRegistry channels) {
            this.stub = GoodsReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptValidationService"));
        }

        @Override
        public void apply(Entry row) {
            stub.scoreGoodsReceipt(ScoreGoodsReceiptRequest.newBuilder()
                    .setGoodsReceipt(GoodsReceipt.newBuilder().setNotes(row.stressTestId()))
                    .build());
        }
    }

    /** Writes rows to acme.certificates.v1.CertificateCalculationService. */
    static final class CertificateCalculationWriter implements Writer {
        private final CertificateCalculationServiceGrpc.CertificateCalculationServiceBlockingStub stub;

        CertificateCalculationWriter(ChannelRegistry channels) {
            this.stub = CertificateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateCalculationService"));
        }

        @Override
        public void apply(Entry row) {
            stub.compareCertificateOptions(CompareCertificateOptionsRequest.newBuilder()
                    .setCertificate(Certificate.newBuilder().setNotes(row.message()))
                    .build());
        }
    }

    /** Sends rows to acme.ledger.v1.PostingBatchAdminService. */
    static final class PostingBatchAdminWriter implements Writer {
        private final PostingBatchAdminServiceGrpc.PostingBatchAdminServiceBlockingStub stub;

        PostingBatchAdminWriter(ChannelRegistry channels) {
            this.stub = PostingBatchAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchAdminService"));
        }

        @Override
        public void apply(Entry row) {
            stub.restorePostingBatch(RestorePostingBatchRequest.newBuilder()
                    .setDetails(RestorePostingBatchRequest.Details.newBuilder().setReasonCode(row.stressTestId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = StressTestValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestValidationService"));
        var response = origin.previewStressTest(PreviewStressTestRequest.newBuilder().setReason("primary-propagate-stress-test-id").build());
        Entry row = new Entry(
                Text.normalize(response.getStressTest().getStressTestId()),
                Text.normalize(response.getOutcome().getMessage()));
        Map<String, Writer> registry = Map.of(
                "expense-report-query", new ExpenseReportQueryWriter(channels),
                "goods-receipt-validation", new GoodsReceiptValidationWriter(channels),
                "certificate-calculation", new CertificateCalculationWriter(channels),
                "posting-batch-admin", new PostingBatchAdminWriter(channels));
        registry.get("certificate-calculation").apply(row);
    }
}
