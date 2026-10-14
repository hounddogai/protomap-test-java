package com.acme.finance.ops.closeopssync;

import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.GetReceiptRulesRequest;
import com.acme.expenses.v1.ReceiptValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.BrowseFormsRequest;
import com.acme.forms.v1.FormQueryServiceGrpc;
import com.acme.insurance.v1.DeleteUnderwritingReportRequest;
import com.acme.insurance.v1.UnderwritingReportingServiceGrpc;
import com.acme.lending.v1.LoanQueryServiceGrpc;
import com.acme.lending.v1.LookupLoanRequest;

/** Reads acme.insurance.v1.UnderwritingReportingService/DeleteUnderwritingReport and hands what it keeps to the target of its kind. */
final class MirrorUnderwritingReportMessage {
    private MirrorUnderwritingReportMessage() {}

    /** What the job keeps of each DeleteUnderwritingReport response. */
    record Fields(String message, String correlationId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Target {
        final void send(Fields entry) {
            System.out.println("handing off " + entry.message());
            perform(entry);
        }

        protected abstract void perform(Fields entry);
    }

    /** Passes entries to acme.forms.v1.FormQueryService. */
    static final class FormQueryTarget extends Target {
        private final FormQueryServiceGrpc.FormQueryServiceBlockingStub stub;

        FormQueryTarget(ChannelRegistry channels) {
            this.stub = FormQueryServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormQueryService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.browseForms(BrowseFormsRequest.newBuilder()
                    .setFilter(BrowseFormsRequest.Filter.newBuilder().setQuery(entry.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .build());
        }
    }

    /** Hands entries to acme.lending.v1.LoanQueryService. */
    static final class LoanQueryTarget extends Target {
        private final LoanQueryServiceGrpc.LoanQueryServiceBlockingStub stub;

        LoanQueryTarget(ChannelRegistry channels) {
            this.stub = LoanQueryServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanQueryService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.lookupLoan(LookupLoanRequest.newBuilder().setLoanId(entry.correlationId()).build());
        }
    }

    /** Sends entries to acme.expenses.v1.ReceiptValidationService. */
    static final class ReceiptValidationTarget extends Target {
        private final ReceiptValidationServiceGrpc.ReceiptValidationServiceBlockingStub stub;

        ReceiptValidationTarget(ChannelRegistry channels) {
            this.stub = ReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptValidationService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.getReceiptRules(GetReceiptRulesRequest.newBuilder().setReceiptId(entry.correlationId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = UnderwritingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingReportingService"));
        var got = reader.deleteUnderwritingReport(DeleteUnderwritingReportRequest.newBuilder().setEtag("default-mirror-underwriting-report-message").build());
        Fields entry = new Fields(got.getResult().getMessage(), got.getResult().getCorrelationId());
        Target target = new FormQueryTarget(channels);
        target.send(entry);
    }
}
