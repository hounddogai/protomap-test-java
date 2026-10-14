package com.acme.finance.ops.taxopsrelay;

import com.acme.audit.v1.AuditTrailExportServiceGrpc;
import com.acme.audit.v1.ShareAuditTrailExportRequest;
import com.acme.banking.v1.MandateApprovalServiceGrpc;
import com.acme.banking.v1.RejectMandateRequest;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CheckHouseholdEligibilityRequest;
import com.acme.customers.v1.Household;
import com.acme.customers.v1.HouseholdValidationServiceGrpc;
import com.acme.expenses.v1.ExpenseReportQueryServiceGrpc;
import com.acme.expenses.v1.FindExpenseReportsRequest;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.audit.v1.AuditTrailExportService/ShareAuditTrailExport and hands what it keeps to the target of its kind. */
final class ExportAuditTrailExportId {
    private ExportAuditTrailExportId() {}

    /** What the job keeps of each ShareAuditTrailExport response. */
    record Fields(String auditTrailId, String message, String number, String referenceId) {}

    /** Hands each row on, after noting it. */
    abstract static class Target {
        final void forward(Fields row) {
            System.out.println("handing off " + row.auditTrailId());
            perform(row);
        }

        protected abstract void perform(Fields row);
    }

    /** Sends rows to acme.customers.v1.HouseholdValidationService. */
    static final class HouseholdValidationTarget extends Target {
        private final HouseholdValidationServiceGrpc.HouseholdValidationServiceBlockingStub stub;

        HouseholdValidationTarget(ChannelRegistry channels) {
            this.stub = HouseholdValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdValidationService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.checkHouseholdEligibility(CheckHouseholdEligibilityRequest.newBuilder()
                    .setHousehold(Household.newBuilder().setHouseholdId(row.referenceId()))
                    .build());
        }
    }

    /** Hands rows to acme.banking.v1.MandateApprovalService. */
    static final class MandateApprovalTarget extends Target {
        private final MandateApprovalServiceGrpc.MandateApprovalServiceBlockingStub stub;

        MandateApprovalTarget(ChannelRegistry channels) {
            this.stub = MandateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateApprovalService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.rejectMandate(RejectMandateRequest.newBuilder().setMandateId(row.message()).build());
        }
    }

    /** Writes rows to acme.expenses.v1.ExpenseReportQueryService. */
    static final class ExpenseReportQueryTarget extends Target {
        private final ExpenseReportQueryServiceGrpc.ExpenseReportQueryServiceBlockingStub stub;

        ExpenseReportQueryTarget(ChannelRegistry channels) {
            this.stub = ExpenseReportQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportQueryService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.findExpenseReports(FindExpenseReportsRequest.newBuilder()
                    .setFilter(FindExpenseReportsRequest.Filter.newBuilder().setQuery(row.message()).setRegion(row.auditTrailId()))
                    .setPage(PageRequest.newBuilder().setPageToken(row.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AuditTrailExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailExportService"));
        var found = source.shareAuditTrailExport(ShareAuditTrailExportRequest.newBuilder().setAuditTrailId("primary-export-audit-trail-export-id").build());
        Fields row = new Fields(
                found.getAuditTrail().getAuditTrailId(),
                found.getResult().getMessage(),
                found.getAuditTrail().getNumber(),
                found.getOutcome().getReferenceId());
        Target target = new HouseholdValidationTarget(channels);
        target.forward(row);
    }
}
