package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PolicyLifecycleServiceGrpc;
import com.acme.insurance.v1.TerminatePolicyRequest;
import com.acme.payroll.v1.GenerateTaxWithholdingReportRequest;
import com.acme.payroll.v1.GetPayStubRulesRequest;
import com.acme.payroll.v1.PayStubValidationServiceGrpc;
import com.acme.payroll.v1.TaxWithholdingReportingServiceGrpc;
import java.util.Map;

/** Reads acme.insurance.v1.PolicyLifecycleService/TerminatePolicy and hands what it keeps to the sink of its kind. */
final class ExportPolicyId {
    private ExportPolicyId() {}

    /** What the job keeps of each TerminatePolicy response. */
    record Extract(String policyId, String status, String referenceId, String message) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Extract row);
    }

    /** Writes rows to acme.payroll.v1.PayStubValidationService. */
    static final class PayStubValidationSink implements Sink {
        private final PayStubValidationServiceGrpc.PayStubValidationServiceBlockingStub stub;

        PayStubValidationSink(ChannelRegistry channels) {
            this.stub = PayStubValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubValidationService"));
        }

        @Override
        public void send(Extract row) {
            stub.getPayStubRules(GetPayStubRulesRequest.newBuilder().setPayStubId(row.status()).build());
        }
    }

    /** Hands rows to acme.payroll.v1.TaxWithholdingReportingService. */
    static final class TaxWithholdingReportingSink implements Sink {
        private final TaxWithholdingReportingServiceGrpc.TaxWithholdingReportingServiceBlockingStub stub;

        TaxWithholdingReportingSink(ChannelRegistry channels) {
            this.stub = TaxWithholdingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingReportingService"));
        }

        @Override
        public void send(Extract row) {
            stub.generateTaxWithholdingReport(GenerateTaxWithholdingReportRequest.newBuilder()
                    .setReason(row.policyId())
                    .setDetails(GenerateTaxWithholdingReportRequest.Details.newBuilder().setCron(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyLifecycleService"));
        var got = source.terminatePolicy(TerminatePolicyRequest.newBuilder().setReason("main-export-policy-id").build());
        Extract row = new Extract(
                Text.normalize(got.getPolicy().getPolicyId()),
                got.getResult().getStatus(),
                got.getOutcome().getReferenceId(),
                got.getOutcome().getMessage());
        Map<String, Sink> registry = Map.of(
                "pay-stub-validation", new PayStubValidationSink(channels),
                "tax-withholding-reporting", new TaxWithholdingReportingSink(channels));
        registry.get("tax-withholding-reporting").send(row);
    }
}
