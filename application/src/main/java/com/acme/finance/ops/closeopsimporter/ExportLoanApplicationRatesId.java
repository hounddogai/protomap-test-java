package com.acme.finance.ops.closeopsimporter;

import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseCalculationServiceGrpc;
import com.acme.compliance.v1.QuoteComplianceCaseRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.GetLoanApplicationRatesRequest;
import com.acme.lending.v1.LoanApplicationCalculationServiceGrpc;

/** Reads acme.lending.v1.LoanApplicationCalculationService/GetLoanApplicationRates and hands what it keeps to acme.compliance.v1.ComplianceCaseCalculationService. */
final class ExportLoanApplicationRatesId {
    private ExportLoanApplicationRatesId() {}

    /** What the job keeps of each GetLoanApplicationRates response. */
    record Fields(String correlationId, String notes) {}

    /** Passes snapshots to acme.compliance.v1.ComplianceCaseCalculationService. */
    static final class ComplianceCaseCalculationDestination {
        private final ComplianceCaseCalculationServiceGrpc.ComplianceCaseCalculationServiceBlockingStub stub;

        ComplianceCaseCalculationDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseCalculationService"));
        }

        void apply(Fields snapshot) {
            stub.quoteComplianceCase(QuoteComplianceCaseRequest.newBuilder()
                    .setComplianceCaseId(snapshot.notes())
                    .setComplianceCase(ComplianceCase.newBuilder().setSubject(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LoanApplicationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationCalculationService"));
        var got = upstream.getLoanApplicationRates(GetLoanApplicationRatesRequest.newBuilder().setLoanApplicationId("current-export-loan-application-rates-id").build());
        Fields snapshot = new Fields(got.getResult().getCorrelationId(), got.getLoanApplication().getNotes());
        new ComplianceCaseCalculationDestination(channels).apply(snapshot);
    }
}
