package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;

/** One batched nexus cycle, with what the planners need to act on it. */
public final class BatchedNexusCycle {
    private final String code;
    private final String label;
    private final String counterparty;
    private final String segment;
    private final String invoiceRef;
    private final String channel;
    private final double approvalLimit;
    private final String name;
    private final int valueDate;
    private final String phone;
    private final String unit;
    private BatchedNexusCycleStatus status;

    public BatchedNexusCycle(
            String code,
            String label,
            String counterparty,
            String segment,
            String invoiceRef,
            String channel,
            double approvalLimit,
            String name,
            int valueDate,
            String phone,
            String unit,
            BatchedNexusCycleStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.segment = segment;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.approvalLimit = approvalLimit;
        this.name = name;
        this.valueDate = valueDate;
        this.phone = phone;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getSegment() {
        return segment;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public String getUnit() {
        return unit;
    }

    public BatchedNexusCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedNexusCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedNexusCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedNexusCycleStatus.ACTIVE;
            }
            case PENDING -> {
                return next == BatchedNexusCycleStatus.ACTIVE || next == BatchedNexusCycleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedNexusCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched nexus cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round((double) valueDate * approvalLimit * 100.0) / 100.0;
    }

    public BatchedNexusCycle copy() {
        return new BatchedNexusCycle(
                code,
                label,
                counterparty,
                segment,
                invoiceRef,
                channel,
                approvalLimit,
                name,
                valueDate,
                phone,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
