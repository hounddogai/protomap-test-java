package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a batched cash position allocation and its current status. */
public final class BatchedCashPositionAllocation {
    private final String code;
    private final String title;
    private final double approvalLimit;
    private final String counterparty;
    private final List<String> tags;
    private BatchedCashPositionAllocationStatus status;

    public BatchedCashPositionAllocation(
            String code,
            String title,
            double approvalLimit,
            String counterparty,
            List<String> tags,
            BatchedCashPositionAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.counterparty = counterparty;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public List<String> getTags() {
        return tags;
    }

    public BatchedCashPositionAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCashPositionAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCashPositionAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedCashPositionAllocationStatus.WARMING || next == BatchedCashPositionAllocationStatus.DRAINING;
            }
            case WARMING -> {
                return next == BatchedCashPositionAllocationStatus.READY || next == BatchedCashPositionAllocationStatus.DRAINING;
            }
            case READY -> {
                return next == BatchedCashPositionAllocationStatus.DRAINING || next == BatchedCashPositionAllocationStatus.STOPPED;
            }
            case DRAINING -> {
                return next == BatchedCashPositionAllocationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCashPositionAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched cash position allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public BatchedCashPositionAllocation copy() {
        return new BatchedCashPositionAllocation(code, title, approvalLimit, counterparty, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
