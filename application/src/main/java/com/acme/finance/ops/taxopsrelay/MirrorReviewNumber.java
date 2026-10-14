package com.acme.finance.ops.taxopsrelay;

import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CustomerServiceGrpc;
import com.acme.customers.v1.ListCustomersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.performance.v1.CloneReviewRequest;
import com.acme.performance.v1.ReviewServiceGrpc;
import com.acme.risk.v1.LintRiskScenariosRequest;
import com.acme.risk.v1.RiskScenario;
import com.acme.risk.v1.RiskScenarioValidationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.performance.v1.ReviewService/CloneReview and hands what it keeps to the handoff of its kind. */
final class MirrorReviewNumber {
    private MirrorReviewNumber() {}

    /** What the job keeps of each CloneReview response. */
    record Extract(String number, String status, String reviewId, String notes) {}

    /** Where the job hands each item. */
    interface Handoff {
        void send(Extract item);
    }

    /** Writes items to acme.customers.v1.CustomerService. */
    static final class CustomerHandoff implements Handoff {
        private final CustomerServiceGrpc.CustomerServiceBlockingStub stub;

        CustomerHandoff(ChannelRegistry channels) {
            this.stub = CustomerServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerService"));
        }

        @Override
        public void send(Extract item) {
            stub.listCustomers(ListCustomersRequest.newBuilder()
                    .setFilter(ListCustomersRequest.Filter.newBuilder().setRegion(item.number()))
                    .setOrderBy(item.reviewId())
                    .setPage(PageRequest.newBuilder().setPageToken(item.status()))
                    .build());
        }
    }

    /** Passes items to acme.risk.v1.RiskScenarioValidationService. */
    static final class RiskScenarioValidationHandoff implements Handoff {
        private final RiskScenarioValidationServiceGrpc.RiskScenarioValidationServiceBlockingStub stub;

        RiskScenarioValidationHandoff(ChannelRegistry channels) {
            this.stub = RiskScenarioValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioValidationService"));
        }

        @Override
        public void send(Extract item) {
            stub.lintRiskScenarios(LintRiskScenariosRequest.newBuilder()
                    .setDetails(LintRiskScenariosRequest.Details.newBuilder().setLocale(item.reviewId()))
                    .setRiskScenario(RiskScenario.newBuilder().setSubject(item.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ReviewServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewService"));
        var reply = upstream.cloneReview(CloneReviewRequest.newBuilder().setRequestId("nightly-mirror-review-number").build());
        Extract item = new Extract(
                reply.getReview().getNumber(),
                Text.normalize(reply.getResult().getStatus()),
                reply.getReview().getReviewId(),
                reply.getReview().getNotes());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "customer", () -> new CustomerHandoff(channels),
                "risk-scenario-validation", () -> new RiskScenarioValidationHandoff(channels));
        factories.get("customer").get().send(item);
    }
}
