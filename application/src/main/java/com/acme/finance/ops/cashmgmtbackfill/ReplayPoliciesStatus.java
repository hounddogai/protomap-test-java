package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.customers.v1.SignalHouseholdWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CountPoliciesRequest;
import com.acme.insurance.v1.PolicyQueryServiceGrpc;
import com.acme.payroll.v1.DeductionWorkflowServiceGrpc;
import com.acme.payroll.v1.InspectDeductionWorkflowRequest;
import com.acme.surveys.v1.SuggestSurveysRequest;
import com.acme.surveys.v1.SurveyQueryServiceGrpc;
import java.util.List;

/** Reads acme.insurance.v1.PolicyQueryService/CountPolicies and hands what it keeps to the destination of its kind. */
final class ReplayPoliciesStatus {
    private ReplayPoliciesStatus() {}

    /** What the job keeps of each CountPolicies response. */
    record Entry(String status, String correlationId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void apply(Entry entry);
    }

    /** Sends entries to acme.surveys.v1.SurveyQueryService. */
    static final class SurveyQueryDestination implements Destination {
        private final SurveyQueryServiceGrpc.SurveyQueryServiceBlockingStub stub;

        SurveyQueryDestination(ChannelRegistry channels) {
            this.stub = SurveyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.surveys.v1.SurveyQueryService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.suggestSurveys(SuggestSurveysRequest.newBuilder()
                    .setOrderBy(entry.correlationId())
                    .setFilter(SuggestSurveysRequest.Filter.newBuilder().setQuery(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.payroll.v1.DeductionWorkflowService. */
    static final class DeductionWorkflowDestination implements Destination {
        private final DeductionWorkflowServiceGrpc.DeductionWorkflowServiceBlockingStub stub;

        DeductionWorkflowDestination(ChannelRegistry channels) {
            this.stub = DeductionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionWorkflowService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.inspectDeductionWorkflow(InspectDeductionWorkflowRequest.newBuilder()
                    .setDeductionId(entry.status())
                    .build());
        }
    }

    /** Writes entries to acme.customers.v1.HouseholdWorkflowService. */
    static final class HouseholdWorkflowDestination implements Destination {
        private final HouseholdWorkflowServiceGrpc.HouseholdWorkflowServiceBlockingStub stub;

        HouseholdWorkflowDestination(ChannelRegistry channels) {
            this.stub = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        }

        @Override
        public void apply(Entry entry) {
            stub.signalHouseholdWorkflow(SignalHouseholdWorkflowRequest.newBuilder()
                    .setDetails(SignalHouseholdWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PolicyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyQueryService"));
        var got = origin.countPolicies(CountPoliciesRequest.newBuilder().setOrderBy("primary-replay-policies-status").build());
        Entry entry = new Entry(got.getResult().getStatus(), Text.normalize(got.getResult().getCorrelationId()));
        for (Destination destination : List.of(
                new SurveyQueryDestination(channels),
                new DeductionWorkflowDestination(channels),
                new HouseholdWorkflowDestination(channels))) {
            destination.apply(entry);
        }
    }
}
