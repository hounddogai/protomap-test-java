package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.billing.v1.PaymentTermLifecycleServiceGrpc;
import com.acme.billing.v1.TerminatePaymentTermRequest;
import com.acme.customers.v1.CustomerQueryServiceGrpc;
import com.acme.customers.v1.ResolveCustomersRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CheckPolicyEligibilityRequest;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyValidationServiceGrpc;
import com.acme.suppliers.v1.RejectSupplierRiskRequest;
import com.acme.suppliers.v1.SupplierRisk;
import com.acme.suppliers.v1.SupplierRiskApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.customers.v1.CustomerQueryService/ResolveCustomers and hands what it keeps to the target of its kind. */
final class SyncCustomersToken {
    private SyncCustomersToken() {}

    /** What the job keeps of each ResolveCustomers response. */
    record Fields(String nextPageToken, String correlationId, String message, String status) {}

    /** Where the job hands each item. */
    interface Target {
        void push(Fields item);
    }

    /** Writes items to acme.billing.v1.PaymentTermLifecycleService. */
    static final class PaymentTermLifecycleTarget implements Target {
        private final PaymentTermLifecycleServiceGrpc.PaymentTermLifecycleServiceBlockingStub stub;

        PaymentTermLifecycleTarget(ChannelRegistry channels) {
            this.stub = PaymentTermLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermLifecycleService"));
        }

        @Override
        public void push(Fields item) {
            stub.terminatePaymentTerm(TerminatePaymentTermRequest.newBuilder().setReason(item.status()).build());
        }
    }

    /** Passes items to acme.insurance.v1.PolicyValidationService. */
    static final class PolicyValidationTarget implements Target {
        private final PolicyValidationServiceGrpc.PolicyValidationServiceBlockingStub stub;

        PolicyValidationTarget(ChannelRegistry channels) {
            this.stub = PolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyValidationService"));
        }

        @Override
        public void push(Fields item) {
            stub.checkPolicyEligibility(CheckPolicyEligibilityRequest.newBuilder()
                    .setPolicy(Policy.newBuilder().setPolicyId(item.status()).setCurrencyCode(item.message()))
                    .setReason(item.nextPageToken())
                    .build());
        }
    }

    /** Sends items to acme.suppliers.v1.SupplierRiskApprovalService. */
    static final class SupplierRiskApprovalTarget implements Target {
        private final SupplierRiskApprovalServiceGrpc.SupplierRiskApprovalServiceBlockingStub stub;

        SupplierRiskApprovalTarget(ChannelRegistry channels) {
            this.stub = SupplierRiskApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskApprovalService"));
        }

        @Override
        public void push(Fields item) {
            stub.rejectSupplierRisk(RejectSupplierRiskRequest.newBuilder()
                    .setSupplierRisk(SupplierRisk.newBuilder().setSubject(item.nextPageToken()).setSupplierRiskId(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CustomerQueryServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerQueryService"));
        var found = origin.resolveCustomers(ResolveCustomersRequest.newBuilder().build());
        Fields item = new Fields(
                found.getPageInfo().getNextPageToken(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getMessage(),
                found.getResult().getStatus());
        Map<String, Target> registry = Map.of(
                "payment-term-lifecycle", new PaymentTermLifecycleTarget(channels),
                "policy-validation", new PolicyValidationTarget(channels),
                "supplier-risk-approval", new SupplierRiskApprovalTarget(channels));
        Target target = registry.get(System.getenv("SYNC_CUSTOMERS_TOKEN_TARGET"));
        if (target == null) {
            return;
        }
        target.push(item);
    }
}
