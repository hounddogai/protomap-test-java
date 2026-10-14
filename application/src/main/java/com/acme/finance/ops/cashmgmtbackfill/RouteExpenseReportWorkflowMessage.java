package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.assets.v1.Depreciation;
import com.acme.assets.v1.DepreciationCalculationServiceGrpc;
import com.acme.assets.v1.EstimateDepreciationRequest;
import com.acme.expenses.v1.ExpenseReportWorkflowServiceGrpc;
import com.acme.expenses.v1.SignalExpenseReportWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.personalization.v1.Profile;
import com.acme.personalization.v1.ProfileServiceGrpc;
import com.acme.personalization.v1.UpdateProfileRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.expenses.v1.ExpenseReportWorkflowService/SignalExpenseReportWorkflow and hands what it keeps to the sink of its kind. */
final class RouteExpenseReportWorkflowMessage {
    private RouteExpenseReportWorkflowMessage() {}

    /** What the job keeps of each SignalExpenseReportWorkflow response. */
    record Fields(String message, String outcomeMessage) {}

    /** Where the job hands each item. */
    interface Sink {
        void push(Fields item);
    }

    /** Writes items to acme.assets.v1.DepreciationCalculationService. */
    static final class DepreciationCalculationSink implements Sink {
        private final DepreciationCalculationServiceGrpc.DepreciationCalculationServiceBlockingStub stub;

        DepreciationCalculationSink(ChannelRegistry channels) {
            this.stub = DepreciationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationCalculationService"));
        }

        @Override
        public void push(Fields item) {
            stub.estimateDepreciation(EstimateDepreciationRequest.newBuilder()
                    .setDepreciation(Depreciation.newBuilder().setDepreciationId(item.outcomeMessage()))
                    .setReason(item.message())
                    .build());
        }
    }

    /** Sends items to acme.personalization.v1.ProfileService. */
    static final class ProfileSink implements Sink {
        private final ProfileServiceGrpc.ProfileServiceBlockingStub stub;

        ProfileSink(ChannelRegistry channels) {
            this.stub = ProfileServiceGrpc.newBlockingStub(channels.lookup("acme.personalization.v1.ProfileService"));
        }

        @Override
        public void push(Fields item) {
            stub.updateProfile(UpdateProfileRequest.newBuilder()
                    .setProfile(Profile.newBuilder().setProfileId(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExpenseReportWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportWorkflowService"));
        var reply = source.signalExpenseReportWorkflow(SignalExpenseReportWorkflowRequest.newBuilder().setReason("primary-route-expense-report-workflow-message").build());
        Fields item = new Fields(Text.normalize(reply.getResult().getMessage()), reply.getOutcome().getMessage());
        Map<String, Supplier<Sink>> factories = Map.of(
                "depreciation-calculation", () -> new DepreciationCalculationSink(channels),
                "profile", () -> new ProfileSink(channels));
        factories.get("depreciation-calculation").get().push(item);
    }
}
