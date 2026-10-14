package com.acme.finance.ops.investorauditor;

import com.acme.configuration.v1.ConfigSetCalculationServiceGrpc;
import com.acme.configuration.v1.ExplainConfigSetCalculationRequest;
import com.acme.customers.v1.CountPreferenceTotalsRequest;
import com.acme.customers.v1.PreferenceReportingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PolicyCalculationServiceGrpc;
import com.acme.insurance.v1.RecalculatePoliciesRequest;
import com.acme.lending.v1.ApproveCollateralRequest;
import com.acme.lending.v1.CollateralApprovalServiceGrpc;

/** Reads acme.lending.v1.CollateralApprovalService/ApproveCollateral and hands what it keeps to the target of its kind. */
final class RouteCollateralId {
    private RouteCollateralId() {}

    /** What the job keeps of each ApproveCollateral response. */
    record Row(String collateralId, String code) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Target {
        final void apply(Row snapshot) {
            System.out.println("handing off " + snapshot.collateralId());
            perform(snapshot);
        }

        protected abstract void perform(Row snapshot);
    }

    /** Sends snapshots to acme.customers.v1.PreferenceReportingService. */
    static final class PreferenceReportingTarget extends Target {
        private final PreferenceReportingServiceGrpc.PreferenceReportingServiceBlockingStub stub;

        PreferenceReportingTarget(ChannelRegistry channels) {
            this.stub = PreferenceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceReportingService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.countPreferenceTotals(CountPreferenceTotalsRequest.newBuilder()
                    .setFilter(CountPreferenceTotalsRequest.Filter.newBuilder().setQuery(snapshot.code()))
                    .setOrderBy(snapshot.collateralId())
                    .build());
        }
    }

    /** Passes snapshots to acme.insurance.v1.PolicyCalculationService. */
    static final class PolicyCalculationTarget extends Target {
        private final PolicyCalculationServiceGrpc.PolicyCalculationServiceBlockingStub stub;

        PolicyCalculationTarget(ChannelRegistry channels) {
            this.stub = PolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyCalculationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.recalculatePolicies(RecalculatePoliciesRequest.newBuilder()
                    .setDetails(RecalculatePoliciesRequest.Details.newBuilder().setCurrencyCode(snapshot.code()))
                    .build());
        }
    }

    /** Passes snapshots to acme.configuration.v1.ConfigSetCalculationService. */
    static final class ConfigSetCalculationTarget extends Target {
        private final ConfigSetCalculationServiceGrpc.ConfigSetCalculationServiceBlockingStub stub;

        ConfigSetCalculationTarget(ChannelRegistry channels) {
            this.stub = ConfigSetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.configuration.v1.ConfigSetCalculationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.explainConfigSetCalculation(ExplainConfigSetCalculationRequest.newBuilder()
                    .setConfigSetId(snapshot.code())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CollateralApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralApprovalService"));
        var response = origin.approveCollateral(ApproveCollateralRequest.newBuilder().setCollateralId("default-route-collateral-id").build());
        Row snapshot = new Row(
                Text.normalize(response.getCollateral().getCollateralId()),
                Text.normalize(response.getCollateral().getCode()));
        Target target = new PolicyCalculationTarget(channels);
        target.apply(snapshot);
    }
}
