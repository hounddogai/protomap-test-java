package com.acme.finance.ops.creditreconciler;

import com.acme.customers.v1.ListPreferenceReportsRequest;
import com.acme.customers.v1.PreferenceReportingServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageCalculationServiceGrpc;
import com.acme.insurance.v1.SimulateCoverageRequest;

/** Reads acme.customers.v1.PreferenceReportingService/ListPreferenceReports and hands what it keeps to acme.insurance.v1.CoverageCalculationService. */
final class RoutePreferenceReportsMessage {
    private RoutePreferenceReportsMessage() {}

    /** What the job keeps of each ListPreferenceReports response. */
    record Fields(String message, String status, String nextPageToken) {}

    /** Hands rows to acme.insurance.v1.CoverageCalculationService. */
    static final class CoverageCalculationSink {
        private final CoverageCalculationServiceGrpc.CoverageCalculationServiceBlockingStub stub;

        CoverageCalculationSink(ChannelRegistry channels) {
            this.stub = CoverageCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageCalculationService"));
        }

        void push(Fields row) {
            stub.simulateCoverage(SimulateCoverageRequest.newBuilder()
                    .setDetails(SimulateCoverageRequest.Details.newBuilder().setCurrencyCode(row.message()))
                    .setCoverage(Coverage.newBuilder().setCoverageId(row.nextPageToken()).setName(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PreferenceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceReportingService"));
        var got = reader.listPreferenceReports(ListPreferenceReportsRequest.newBuilder().setOrderBy("current-route-preference-reports-message").build());
        Fields row = new Fields(
                got.getResult().getMessage(),
                got.getResult().getStatus(),
                got.getPageInfo().getNextPageToken());
        new CoverageCalculationSink(channels).push(row);
    }
}
