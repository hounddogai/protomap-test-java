package com.acme.finance.ops.spendctlreconciler;

import com.acme.budgeting.v1.BudgetServiceGrpc;
import com.acme.budgeting.v1.GetBudgetRequest;
import com.acme.contracts.v1.GetObligationRulesRequest;
import com.acme.contracts.v1.ObligationValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.RecalculateSoftwareLicensesRequest;
import com.acme.licensing.v1.SoftwareLicenseCalculationServiceGrpc;
import com.acme.recommendations.v1.GetRecommendationSetRequest;
import com.acme.recommendations.v1.RecommendationSetServiceGrpc;

/** Reads acme.recommendations.v1.RecommendationSetService/GetRecommendationSet and hands what it keeps to the handoff of its kind. */
final class CarryRecommendationSetNumber {
    private CarryRecommendationSetNumber() {}

    /** What the job keeps of each GetRecommendationSet response. */
    record Row(String number, String notes) {}

    /** Where the job hands each item. */
    interface Handoff {
        void push(Row item);
    }

    /** Passes items to acme.licensing.v1.SoftwareLicenseCalculationService. */
    static final class SoftwareLicenseCalculationHandoff implements Handoff {
        private final SoftwareLicenseCalculationServiceGrpc.SoftwareLicenseCalculationServiceBlockingStub stub;

        SoftwareLicenseCalculationHandoff(ChannelRegistry channels) {
            this.stub = SoftwareLicenseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseCalculationService"));
        }

        @Override
        public void push(Row item) {
            stub.recalculateSoftwareLicenses(RecalculateSoftwareLicensesRequest.newBuilder()
                    .setReason(item.number())
                    .setDetails(RecalculateSoftwareLicensesRequest.Details.newBuilder().setCurrencyCode(item.notes()))
                    .build());
        }
    }

    /** Sends items to acme.contracts.v1.ObligationValidationService. */
    static final class ObligationValidationHandoff implements Handoff {
        private final ObligationValidationServiceGrpc.ObligationValidationServiceBlockingStub stub;

        ObligationValidationHandoff(ChannelRegistry channels) {
            this.stub = ObligationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationValidationService"));
        }

        @Override
        public void push(Row item) {
            stub.getObligationRules(GetObligationRulesRequest.newBuilder().setObligationId(item.notes()).build());
        }
    }

    /** Writes items to acme.budgeting.v1.BudgetService. */
    static final class BudgetHandoff implements Handoff {
        private final BudgetServiceGrpc.BudgetServiceBlockingStub stub;

        BudgetHandoff(ChannelRegistry channels) {
            this.stub = BudgetServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetService"));
        }

        @Override
        public void push(Row item) {
            stub.getBudget(GetBudgetRequest.newBuilder().setBudgetId(item.number()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RecommendationSetServiceGrpc.newBlockingStub(channels.lookup("acme.recommendations.v1.RecommendationSetService"));
        var got = source.getRecommendationSet(GetRecommendationSetRequest.newBuilder().setRecommendationSetId("live-carry-recommendation-set-number").build());
        Row item = new Row(
                got.getRecommendationSet().getNumber(),
                Text.normalize(got.getRecommendationSet().getNotes()));
        routeCarryRecommendationSetNumber("obligation-validation", item, channels);
    }

    /** Hands an item to the handoff of its kind. */
    static void routeCarryRecommendationSetNumber(String kind, Row item, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "software-license-calculation" -> new SoftwareLicenseCalculationHandoff(channels);
            case "obligation-validation" -> new ObligationValidationHandoff(channels);
            case "budget" -> new BudgetHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.push(item);
    }
}
