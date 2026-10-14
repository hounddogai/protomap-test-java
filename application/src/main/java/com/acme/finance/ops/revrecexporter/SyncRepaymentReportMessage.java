package com.acme.finance.ops.revrecexporter;

import com.acme.boxoffice.v1.BoxOfficeSaleQueryServiceGrpc;
import com.acme.boxoffice.v1.SuggestBoxOfficeSalesRequest;
import com.acme.community.v1.CloneForumRequest;
import com.acme.community.v1.Forum;
import com.acme.community.v1.ForumServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.EstimateFormRequest;
import com.acme.forms.v1.Form;
import com.acme.forms.v1.FormCalculationServiceGrpc;
import com.acme.lending.v1.RepaymentReportingServiceGrpc;
import com.acme.lending.v1.ShareRepaymentReportRequest;
import java.util.Map;

/** Reads acme.lending.v1.RepaymentReportingService/ShareRepaymentReport and hands what it keeps to the destination of its kind. */
final class SyncRepaymentReportMessage {
    private SyncRepaymentReportMessage() {}

    /** What the job keeps of each ShareRepaymentReport response. */
    record Snapshot(String message, String status) {}

    /** Where the job hands each item. */
    interface Destination {
        void deliver(Snapshot item);
    }

    /** Writes items to acme.forms.v1.FormCalculationService. */
    static final class FormCalculationDestination implements Destination {
        private final FormCalculationServiceGrpc.FormCalculationServiceBlockingStub stub;

        FormCalculationDestination(ChannelRegistry channels) {
            this.stub = FormCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormCalculationService"));
        }

        @Override
        public void deliver(Snapshot item) {
            stub.estimateForm(EstimateFormRequest.newBuilder()
                    .setFormId(item.message())
                    .setForm(Form.newBuilder().setNotes(item.status()))
                    .build());
        }
    }

    /** Passes items to acme.boxoffice.v1.BoxOfficeSaleQueryService. */
    static final class BoxOfficeSaleQueryDestination implements Destination {
        private final BoxOfficeSaleQueryServiceGrpc.BoxOfficeSaleQueryServiceBlockingStub stub;

        BoxOfficeSaleQueryDestination(ChannelRegistry channels) {
            this.stub = BoxOfficeSaleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleQueryService"));
        }

        @Override
        public void deliver(Snapshot item) {
            stub.suggestBoxOfficeSales(SuggestBoxOfficeSalesRequest.newBuilder().setOrderBy(item.message()).build());
        }
    }

    /** Passes items to acme.community.v1.ForumService. */
    static final class ForumDestination implements Destination {
        private final ForumServiceGrpc.ForumServiceBlockingStub stub;

        ForumDestination(ChannelRegistry channels) {
            this.stub = ForumServiceGrpc.newBlockingStub(channels.lookup("acme.community.v1.ForumService"));
        }

        @Override
        public void deliver(Snapshot item) {
            stub.cloneForum(CloneForumRequest.newBuilder()
                    .setForum(Forum.newBuilder().setParentId(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RepaymentReportingServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentReportingService"));
        var response = source.shareRepaymentReport(ShareRepaymentReportRequest.newBuilder().setRepaymentId("default-sync-repayment-report-message").build());
        Snapshot item = new Snapshot(
                Text.normalize(response.getOutcome().getMessage()),
                response.getResult().getStatus());
        Map<String, Destination> registry = Map.of(
                "form-calculation", new FormCalculationDestination(channels),
                "box-office-sale-query", new BoxOfficeSaleQueryDestination(channels),
                "forum", new ForumDestination(channels));
        Destination destination = registry.get(System.getenv("SYNC_REPAYMENT_REPORT_MESSAGE_TARGET"));
        if (destination == null) {
            return;
        }
        destination.deliver(item);
    }
}
