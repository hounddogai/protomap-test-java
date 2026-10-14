package com.acme.finance.ops.closeopsimporter;

import com.acme.anomalies.v1.AnomalyServiceGrpc;
import com.acme.anomalies.v1.BatchGetAnomaliesRequest;
import com.acme.banking.v1.ApproveMandateRequest;
import com.acme.banking.v1.MandateApprovalServiceGrpc;
import com.acme.concessions.v1.ConcessionStandCalculationServiceGrpc;
import com.acme.concessions.v1.GetConcessionStandRatesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.RecallRepaymentRequest;
import com.acme.lending.v1.RepaymentApprovalServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.anomalies.v1.AnomalyService/BatchGetAnomalies and hands what it keeps to the destination of its kind. */
final class CarryGetAnomaliesId {
    private CarryGetAnomaliesId() {}

    /** What the job keeps of each BatchGetAnomalies response. */
    record Entry(String correlationId, String message, String nextPageToken, String status) {}

    /** Where the job hands each row. */
    interface Destination {
        void deliver(Entry row);
    }

    /** Passes rows to acme.concessions.v1.ConcessionStandCalculationService. */
    static final class ConcessionStandCalculationDestination implements Destination {
        private final ConcessionStandCalculationServiceGrpc.ConcessionStandCalculationServiceBlockingStub stub;

        ConcessionStandCalculationDestination(ChannelRegistry channels) {
            this.stub = ConcessionStandCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandCalculationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.getConcessionStandRates(GetConcessionStandRatesRequest.newBuilder()
                    .setConcessionStandId(row.nextPageToken())
                    .build());
        }
    }

    /** Hands rows to acme.banking.v1.MandateApprovalService. */
    static final class MandateApprovalDestination implements Destination {
        private final MandateApprovalServiceGrpc.MandateApprovalServiceBlockingStub stub;

        MandateApprovalDestination(ChannelRegistry channels) {
            this.stub = MandateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateApprovalService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.approveMandate(ApproveMandateRequest.newBuilder().setReason(row.nextPageToken()).build());
        }
    }

    /** Passes rows to acme.lending.v1.RepaymentApprovalService. */
    static final class RepaymentApprovalDestination implements Destination {
        private final RepaymentApprovalServiceGrpc.RepaymentApprovalServiceBlockingStub stub;

        RepaymentApprovalDestination(ChannelRegistry channels) {
            this.stub = RepaymentApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentApprovalService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.recallRepayment(RecallRepaymentRequest.newBuilder()
                    .setReason(row.nextPageToken())
                    .setDetails(RecallRepaymentRequest.Details.newBuilder().setComment(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AnomalyServiceGrpc.newBlockingStub(channels.lookup("acme.anomalies.v1.AnomalyService"));
        var reply = origin.batchGetAnomalies(BatchGetAnomaliesRequest.newBuilder().build());
        Entry row = new Entry(
                reply.getResult().getCorrelationId(),
                Text.normalize(reply.getResult().getMessage()),
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getStatus());
        Map<String, Supplier<Destination>> factories = Map.of(
                "concession-stand-calculation", () -> new ConcessionStandCalculationDestination(channels),
                "mandate-approval", () -> new MandateApprovalDestination(channels),
                "repayment-approval", () -> new RepaymentApprovalDestination(channels));
        factories.get("concession-stand-calculation").get().deliver(row);
    }
}
