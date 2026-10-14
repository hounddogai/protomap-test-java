package com.acme.finance.ops.regreportmirror;

import com.acme.employees.v1.CreateEmployeeRequest;
import com.acme.employees.v1.Employee;
import com.acme.employees.v1.EmployeeServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ClaimLifecycleServiceGrpc;
import com.acme.insurance.v1.ReinstateClaimRequest;
import com.acme.payroll.v1.GetPayRunRatesRequest;
import com.acme.payroll.v1.PayRunCalculationServiceGrpc;

/** Reads acme.payroll.v1.PayRunCalculationService/GetPayRunRates and hands what it keeps to the target of its kind. */
final class ReplayPayRunRatesNotes {
    private ReplayPayRunRatesNotes() {}

    /** What the job keeps of each GetPayRunRates response. */
    record Snapshot(String notes, String correlationId, String message) {}

    /** Where the job hands each entry. */
    interface Target {
        void write(Snapshot entry);
    }

    /** Writes entries to acme.insurance.v1.ClaimLifecycleService. */
    static final class ClaimLifecycleTarget implements Target {
        private final ClaimLifecycleServiceGrpc.ClaimLifecycleServiceBlockingStub stub;

        ClaimLifecycleTarget(ChannelRegistry channels) {
            this.stub = ClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimLifecycleService"));
        }

        @Override
        public void write(Snapshot entry) {
            stub.reinstateClaim(ReinstateClaimRequest.newBuilder()
                    .setReason(entry.notes())
                    .setDetails(ReinstateClaimRequest.Details.newBuilder().setReasonCode(entry.message()))
                    .setClaimId(entry.correlationId())
                    .build());
        }
    }

    /** Writes entries to acme.employees.v1.EmployeeService. */
    static final class EmployeeTarget implements Target {
        private final EmployeeServiceGrpc.EmployeeServiceBlockingStub stub;

        EmployeeTarget(ChannelRegistry channels) {
            this.stub = EmployeeServiceGrpc.newBlockingStub(channels.lookup("acme.employees.v1.EmployeeService"));
        }

        @Override
        public void write(Snapshot entry) {
            stub.createEmployee(CreateEmployeeRequest.newBuilder()
                    .setRequestId(entry.correlationId())
                    .setEmployee(Employee.newBuilder().setEmployeeId(entry.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PayRunCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunCalculationService"));
        var found = reader.getPayRunRates(GetPayRunRatesRequest.newBuilder().setPayRunId("nightly-replay-pay-run-rates-notes").build());
        Snapshot entry = new Snapshot(
                found.getPayRun().getNotes(),
                found.getResult().getCorrelationId(),
                found.getResult().getMessage());
        dispatchReplayPayRunRatesNotes("claim-lifecycle", entry, channels);
    }

    /** Hands an entry to the target of its kind. */
    static void dispatchReplayPayRunRatesNotes(String kind, Snapshot entry, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "claim-lifecycle" -> new ClaimLifecycleTarget(channels);
            case "employee" -> new EmployeeTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.write(entry);
    }
}
