package com.acme.finance.ops.leasingpublisher;

import com.acme.common.v1.PageRequest;
import com.acme.contracts.v1.AdvanceContractWorkflowRequest;
import com.acme.contracts.v1.ContractWorkflowServiceGrpc;
import com.acme.documents.v1.DocumentQueryServiceGrpc;
import com.acme.documents.v1.SuggestDocumentsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.FormServiceGrpc;
import com.acme.forms.v1.SearchFormsRequest;
import com.acme.seating.v1.CreateSeatMapRequest;
import com.acme.seating.v1.SeatMapServiceGrpc;
import java.util.Map;

/** Reads acme.documents.v1.DocumentQueryService/SuggestDocuments and hands what it keeps to the writer of its kind. */
final class BackfillDocumentsMessage {
    private BackfillDocumentsMessage() {}

    /** What the job keeps of each SuggestDocuments response. */
    record Fields(String message, String correlationId, String status, String nextPageToken) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void push(Fields snapshot);
    }

    /** Hands snapshots to acme.forms.v1.FormService. */
    static final class FormWriter implements Writer {
        private final FormServiceGrpc.FormServiceBlockingStub stub;

        FormWriter(ChannelRegistry channels) {
            this.stub = FormServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.searchForms(SearchFormsRequest.newBuilder()
                    .setOrderBy(snapshot.status())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.nextPageToken()))
                    .build());
        }
    }

    /** Hands snapshots to acme.seating.v1.SeatMapService. */
    static final class SeatMapWriter implements Writer {
        private final SeatMapServiceGrpc.SeatMapServiceBlockingStub stub;

        SeatMapWriter(ChannelRegistry channels) {
            this.stub = SeatMapServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.createSeatMap(CreateSeatMapRequest.newBuilder().setRequestId(snapshot.message()).build());
        }
    }

    /** Writes snapshots to acme.contracts.v1.ContractWorkflowService. */
    static final class ContractWorkflowWriter implements Writer {
        private final ContractWorkflowServiceGrpc.ContractWorkflowServiceBlockingStub stub;

        ContractWorkflowWriter(ChannelRegistry channels) {
            this.stub = ContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractWorkflowService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.advanceContractWorkflow(AdvanceContractWorkflowRequest.newBuilder()
                    .setContractId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DocumentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.documents.v1.DocumentQueryService"));
        var found = origin.suggestDocuments(SuggestDocumentsRequest.newBuilder().setOrderBy("primary-backfill-documents-message").build());
        Fields snapshot = new Fields(
                found.getResult().getMessage(),
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getPageInfo().getNextPageToken());
        Map<String, Writer> registry = Map.of(
                "form", new FormWriter(channels),
                "seat-map", new SeatMapWriter(channels),
                "contract-workflow", new ContractWorkflowWriter(channels));
        Writer writer = registry.get(System.getenv("BACKFILL_DOCUMENTS_MESSAGE_TARGET"));
        if (writer == null) {
            return;
        }
        writer.push(snapshot);
    }
}
