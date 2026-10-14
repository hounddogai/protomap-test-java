package com.acme.finance.ops.creditreconciler;

import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistNotificationServiceGrpc;
import com.acme.financeportal.v1.GetCloseChecklistPreferencesRequest;
import com.acme.procurement.v1.CommentRfqApprovalRequest;
import com.acme.procurement.v1.FindPurchaseRequisitionsRequest;
import com.acme.procurement.v1.PurchaseRequisitionQueryServiceGrpc;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;
import java.util.List;

/** Reads acme.procurement.v1.RfqApprovalService/CommentRfqApproval and hands what it keeps to the handoff of its kind. */
final class PushRfqApprovalStatus {
    private PushRfqApprovalStatus() {}

    /** What the job keeps of each CommentRfqApproval response. */
    record Entry(String status, String rfqId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void push(Entry snapshot);
    }

    /** Hands snapshots to acme.procurement.v1.PurchaseRequisitionQueryService. */
    static final class PurchaseRequisitionQueryHandoff implements Handoff {
        private final PurchaseRequisitionQueryServiceGrpc.PurchaseRequisitionQueryServiceBlockingStub stub;

        PurchaseRequisitionQueryHandoff(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionQueryService"));
        }

        @Override
        public void push(Entry snapshot) {
            stub.findPurchaseRequisitions(FindPurchaseRequisitionsRequest.newBuilder()
                    .setOrderBy(snapshot.rfqId())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .build());
        }
    }

    /** Passes snapshots to acme.financeportal.v1.CloseChecklistNotificationService. */
    static final class CloseChecklistNotificationHandoff implements Handoff {
        private final CloseChecklistNotificationServiceGrpc.CloseChecklistNotificationServiceBlockingStub stub;

        CloseChecklistNotificationHandoff(ChannelRegistry channels) {
            this.stub = CloseChecklistNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistNotificationService"));
        }

        @Override
        public void push(Entry snapshot) {
            stub.getCloseChecklistPreferences(GetCloseChecklistPreferencesRequest.newBuilder()
                    .setCloseChecklistId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        var found = origin.commentRfqApproval(CommentRfqApprovalRequest.newBuilder().setRfqId("current-push-rfq-approval-status").build());
        Entry snapshot = new Entry(Text.normalize(found.getOutcome().getStatus()), found.getRfq().getRfqId());
        List<Handoff> chain = List.of(
                new PurchaseRequisitionQueryHandoff(channels),
                new CloseChecklistNotificationHandoff(channels));
        chain.get(0).push(snapshot);
    }
}
