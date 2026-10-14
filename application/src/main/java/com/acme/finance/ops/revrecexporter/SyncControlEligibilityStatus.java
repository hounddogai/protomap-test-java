package com.acme.finance.ops.revrecexporter;

import com.acme.admissions.v1.Admission;
import com.acme.admissions.v1.AdmissionCalculationServiceGrpc;
import com.acme.admissions.v1.ExplainAdmissionCalculationRequest;
import com.acme.boxoffice.v1.BoxOfficeSaleQueryServiceGrpc;
import com.acme.boxoffice.v1.SuggestBoxOfficeSalesRequest;
import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.CheckControlEligibilityRequest;
import com.acme.compliance.v1.ControlValidationServiceGrpc;
import com.acme.expenses.v1.RecalculateReceiptsRequest;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.compliance.v1.ControlValidationService/CheckControlEligibility and hands what it keeps to the destination of its kind. */
final class SyncControlEligibilityStatus {
    private SyncControlEligibilityStatus() {}

    /** What the job keeps of each CheckControlEligibility response. */
    record Snapshot(String status, String controlId) {}

    /** Where the job hands each row. */
    interface Destination {
        void push(Snapshot row);
    }

    /** Hands rows to acme.boxoffice.v1.BoxOfficeSaleQueryService. */
    static final class BoxOfficeSaleQueryDestination implements Destination {
        private final BoxOfficeSaleQueryServiceGrpc.BoxOfficeSaleQueryServiceBlockingStub stub;

        BoxOfficeSaleQueryDestination(ChannelRegistry channels) {
            this.stub = BoxOfficeSaleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleQueryService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.suggestBoxOfficeSales(SuggestBoxOfficeSalesRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .setFilter(SuggestBoxOfficeSalesRequest.Filter.newBuilder().setRegion(row.controlId()))
                    .build());
        }
    }

    /** Sends rows to acme.admissions.v1.AdmissionCalculationService. */
    static final class AdmissionCalculationDestination implements Destination {
        private final AdmissionCalculationServiceGrpc.AdmissionCalculationServiceBlockingStub stub;

        AdmissionCalculationDestination(ChannelRegistry channels) {
            this.stub = AdmissionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.admissions.v1.AdmissionCalculationService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.explainAdmissionCalculation(ExplainAdmissionCalculationRequest.newBuilder()
                    .setAdmission(Admission.newBuilder().setSource(row.status()))
                    .build());
        }
    }

    /** Writes rows to acme.expenses.v1.ReceiptCalculationService. */
    static final class ReceiptCalculationDestination implements Destination {
        private final ReceiptCalculationServiceGrpc.ReceiptCalculationServiceBlockingStub stub;

        ReceiptCalculationDestination(ChannelRegistry channels) {
            this.stub = ReceiptCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptCalculationService"));
        }

        @Override
        public void push(Snapshot row) {
            stub.recalculateReceipts(RecalculateReceiptsRequest.newBuilder()
                    .setReceipt(Receipt.newBuilder().setNotes(row.controlId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ControlValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlValidationService"));
        var found = upstream.checkControlEligibility(CheckControlEligibilityRequest.newBuilder().setReason("primary-sync-control-eligibility-status").build());
        Snapshot row = new Snapshot(found.getResult().getStatus(), Text.normalize(found.getControl().getControlId()));
        Map<String, Destination> registry = Map.of(
                "box-office-sale-query", new BoxOfficeSaleQueryDestination(channels),
                "admission-calculation", new AdmissionCalculationDestination(channels),
                "receipt-calculation", new ReceiptCalculationDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("box-office-sale-query")) {
                continue;
            }
            registry.get(kind).push(row);
        }
    }
}
