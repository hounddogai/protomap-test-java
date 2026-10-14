package com.acme.finance.ops.investorauditor;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.ExplainFormCalculationRequest;
import com.acme.forms.v1.Form;
import com.acme.forms.v1.FormCalculationServiceGrpc;
import com.acme.payments.v1.EstimatePaymentRequest;
import com.acme.payments.v1.Payment;
import com.acme.payments.v1.PaymentCalculationServiceGrpc;
import com.acme.returns.v1.QuoteReturnRequestRequest;
import com.acme.returns.v1.ReturnRequest;
import com.acme.returns.v1.ReturnRequestCalculationServiceGrpc;
import com.acme.search.v1.SearchIndexValidationServiceGrpc;
import com.acme.search.v1.ValidateSearchIndexRequest;
import com.acme.shows.v1.ShowCalculationServiceGrpc;
import com.acme.shows.v1.SimulateShowRequest;

/** Reads acme.search.v1.SearchIndexValidationService/ValidateSearchIndex and hands what it keeps to the handoff of its kind. */
final class CarrySearchIndexStatus {
    private CarrySearchIndexStatus() {}

    /** What the job keeps of each ValidateSearchIndex response. */
    record Fields(String status, String searchIndexId, String code) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void deliver(Fields entry);
    }

    /** Hands entries to acme.forms.v1.FormCalculationService. */
    static final class FormCalculationHandoff implements Handoff {
        private final FormCalculationServiceGrpc.FormCalculationServiceBlockingStub stub;

        FormCalculationHandoff(ChannelRegistry channels) {
            this.stub = FormCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormCalculationService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.explainFormCalculation(ExplainFormCalculationRequest.newBuilder()
                    .setForm(Form.newBuilder().setNotes(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.payments.v1.PaymentCalculationService. */
    static final class PaymentCalculationHandoff implements Handoff {
        private final PaymentCalculationServiceGrpc.PaymentCalculationServiceBlockingStub stub;

        PaymentCalculationHandoff(ChannelRegistry channels) {
            this.stub = PaymentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payments.v1.PaymentCalculationService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.estimatePayment(EstimatePaymentRequest.newBuilder()
                    .setPayment(Payment.newBuilder().setPaymentId(entry.code()))
                    .build());
        }
    }

    /** Sends entries to acme.returns.v1.ReturnRequestCalculationService. */
    static final class ReturnRequestCalculationHandoff implements Handoff {
        private final ReturnRequestCalculationServiceGrpc.ReturnRequestCalculationServiceBlockingStub stub;

        ReturnRequestCalculationHandoff(ChannelRegistry channels) {
            this.stub = ReturnRequestCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.returns.v1.ReturnRequestCalculationService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.quoteReturnRequest(QuoteReturnRequestRequest.newBuilder()
                    .setReturnRequest(ReturnRequest.newBuilder().setNumber(entry.status()))
                    .setReturnRequestId(entry.code())
                    .build());
        }
    }

    /** Writes entries to acme.shows.v1.ShowCalculationService. */
    static final class ShowCalculationHandoff implements Handoff {
        private final ShowCalculationServiceGrpc.ShowCalculationServiceBlockingStub stub;

        ShowCalculationHandoff(ChannelRegistry channels) {
            this.stub = ShowCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.shows.v1.ShowCalculationService"));
        }

        @Override
        public void deliver(Fields entry) {
            stub.simulateShow(SimulateShowRequest.newBuilder()
                    .setReason(entry.searchIndexId())
                    .setDetails(SimulateShowRequest.Details.newBuilder().setCurrencyCode(entry.code()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SearchIndexValidationServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexValidationService"));
        var found = source.validateSearchIndex(ValidateSearchIndexRequest.newBuilder().setReason("live-carry-search-index-status").build());
        Fields entry = new Fields(
                found.getResult().getStatus(),
                found.getSearchIndex().getSearchIndexId(),
                found.getSearchIndex().getCode());
        Handoff[] chain = {
            new FormCalculationHandoff(channels),
            new PaymentCalculationHandoff(channels),
            new ReturnRequestCalculationHandoff(channels),
            new ShowCalculationHandoff(channels)
        };
        chain[2].deliver(entry);
    }
}
