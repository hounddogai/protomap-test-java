package com.acme.finance.ops.spendctlbackfill;

import com.acme.accounting.v1.GetReconciliationRatesRequest;
import com.acme.accounting.v1.ReconciliationCalculationServiceGrpc;
import com.acme.budgeting.v1.Budget;
import com.acme.budgeting.v1.BudgetApprovalServiceGrpc;
import com.acme.budgeting.v1.SubmitBudgetRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.NormalizeRiskRegisterRequest;
import com.acme.risk.v1.RiskRegister;
import com.acme.risk.v1.RiskRegisterValidationServiceGrpc;
import java.util.Map;

/** Reads acme.accounting.v1.ReconciliationCalculationService/GetReconciliationRates and hands what it keeps to the target of its kind. */
final class SettleReconciliationRatesSubject {
    private SettleReconciliationRatesSubject() {}

    /** What the job keeps of each GetReconciliationRates response. */
    record Snapshot(String subject, String reconciliationId) {}

    /** Where the job hands each entry. */
    interface Target {
        void write(Snapshot entry);
    }

    /** Passes entries to acme.budgeting.v1.BudgetApprovalService. */
    static final class BudgetApprovalTarget implements Target {
        private final BudgetApprovalServiceGrpc.BudgetApprovalServiceBlockingStub stub;

        BudgetApprovalTarget(ChannelRegistry channels) {
            this.stub = BudgetApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetApprovalService"));
        }

        @Override
        public void write(Snapshot entry) {
            stub.submitBudget(SubmitBudgetRequest.newBuilder()
                    .setBudget(Budget.newBuilder().setCurrencyCode(entry.subject()).setBudgetId(entry.reconciliationId()))
                    .build());
        }
    }

    /** Hands entries to acme.risk.v1.RiskRegisterValidationService. */
    static final class RiskRegisterValidationTarget implements Target {
        private final RiskRegisterValidationServiceGrpc.RiskRegisterValidationServiceBlockingStub stub;

        RiskRegisterValidationTarget(ChannelRegistry channels) {
            this.stub = RiskRegisterValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterValidationService"));
        }

        @Override
        public void write(Snapshot entry) {
            stub.normalizeRiskRegister(NormalizeRiskRegisterRequest.newBuilder()
                    .setRiskRegister(RiskRegister.newBuilder().setParentId(entry.subject()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ReconciliationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationCalculationService"));
        var response = reader.getReconciliationRates(GetReconciliationRatesRequest.newBuilder().setReconciliationId("main-settle-reconciliation-rates-subject").build());
        Snapshot entry = new Snapshot(
                response.getReconciliation().getSubject(),
                response.getReconciliation().getReconciliationId());
        Map<String, Target> registry = Map.of(
                "budget-approval", new BudgetApprovalTarget(channels),
                "risk-register-validation", new RiskRegisterValidationTarget(channels));
        registry.get("risk-register-validation").write(entry);
    }
}
