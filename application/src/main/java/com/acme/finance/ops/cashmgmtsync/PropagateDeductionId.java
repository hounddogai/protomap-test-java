package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditEventAdminServiceGrpc;
import com.acme.audit.v1.LockAuditEventRequest;
import com.acme.contracts.v1.ContractClauseQueryServiceGrpc;
import com.acme.contracts.v1.EscalateObligationRequest;
import com.acme.contracts.v1.LookupContractClauseRequest;
import com.acme.contracts.v1.Obligation;
import com.acme.contracts.v1.ObligationApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.notifications.v1.LookupNotificationRequest;
import com.acme.notifications.v1.NotificationQueryServiceGrpc;
import com.acme.payroll.v1.CalculateDeductionRequest;
import com.acme.payroll.v1.DeductionCalculationServiceGrpc;

/** Reads acme.payroll.v1.DeductionCalculationService/CalculateDeduction and hands what it keeps to the sink of its kind. */
final class PropagateDeductionId {
    private PropagateDeductionId() {}

    /** What the job keeps of each CalculateDeduction response. */
    record Entry(String deductionId, String currencyCode, String message) {}

    /** Where the job hands each item. */
    interface Sink {
        void apply(Entry item);
    }

    /** Writes items to acme.notifications.v1.NotificationQueryService. */
    static final class NotificationQuerySink implements Sink {
        private final NotificationQueryServiceGrpc.NotificationQueryServiceBlockingStub stub;

        NotificationQuerySink(ChannelRegistry channels) {
            this.stub = NotificationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationQueryService"));
        }

        @Override
        public void apply(Entry item) {
            stub.lookupNotification(LookupNotificationRequest.newBuilder().setNotificationId(item.message()).build());
        }
    }

    /** Passes items to acme.contracts.v1.ObligationApprovalService. */
    static final class ObligationApprovalSink implements Sink {
        private final ObligationApprovalServiceGrpc.ObligationApprovalServiceBlockingStub stub;

        ObligationApprovalSink(ChannelRegistry channels) {
            this.stub = ObligationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationApprovalService"));
        }

        @Override
        public void apply(Entry item) {
            stub.escalateObligation(EscalateObligationRequest.newBuilder()
                    .setObligation(Obligation.newBuilder().setObligationId(item.deductionId()))
                    .setObligationId(item.message())
                    .build());
        }
    }

    /** Writes items to acme.audit.v1.AuditEventAdminService. */
    static final class AuditEventAdminSink implements Sink {
        private final AuditEventAdminServiceGrpc.AuditEventAdminServiceBlockingStub stub;

        AuditEventAdminSink(ChannelRegistry channels) {
            this.stub = AuditEventAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventAdminService"));
        }

        @Override
        public void apply(Entry item) {
            stub.lockAuditEvent(LockAuditEventRequest.newBuilder()
                    .setAuditEventId(item.deductionId())
                    .setDetails(LockAuditEventRequest.Details.newBuilder().setReasonCode(item.message()))
                    .build());
        }
    }

    /** Hands items to acme.contracts.v1.ContractClauseQueryService. */
    static final class ContractClauseQuerySink implements Sink {
        private final ContractClauseQueryServiceGrpc.ContractClauseQueryServiceBlockingStub stub;

        ContractClauseQuerySink(ChannelRegistry channels) {
            this.stub = ContractClauseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseQueryService"));
        }

        @Override
        public void apply(Entry item) {
            stub.lookupContractClause(LookupContractClauseRequest.newBuilder()
                    .setContractClauseId(item.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = DeductionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionCalculationService"));
        var reply = source.calculateDeduction(CalculateDeductionRequest.newBuilder().setReason("current-propagate-deduction-id").build());
        Entry item = new Entry(
                Text.normalize(reply.getDeduction().getDeductionId()),
                reply.getBreakdown().getCurrencyCode(),
                reply.getResult().getMessage());
        routePropagateDeductionId("notification-query", item, channels);
    }

    /** Hands an item to the sink of its kind. */
    static void routePropagateDeductionId(String kind, Entry item, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "notification-query" -> new NotificationQuerySink(channels);
            case "obligation-approval" -> new ObligationApprovalSink(channels);
            case "audit-event-admin" -> new AuditEventAdminSink(channels);
            case "contract-clause-query" -> new ContractClauseQuerySink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.apply(item);
    }
}
