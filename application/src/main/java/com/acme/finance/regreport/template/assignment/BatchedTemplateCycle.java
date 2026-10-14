package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;

/** A batched template cycle as the template team keeps it. */
public final class BatchedTemplateCycle {
    private final String code;
    private final String title;
    private int updatedAt;
    private final int durationMinutes;
    private final String glAccount;
    private final double amount;
    private final String segment;
    private final int retries;
    private final String ownerId;
    private final String counterparty;
    private final boolean approved;
    private BatchedTemplateCycleStatus status;

    public BatchedTemplateCycle(
            String code,
            String title,
            int updatedAt,
            int durationMinutes,
            String glAccount,
            double amount,
            String segment,
            int retries,
            String ownerId,
            String counterparty,
            boolean approved,
            BatchedTemplateCycleStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.amount = amount;
        this.segment = segment;
        this.retries = retries;
        this.ownerId = ownerId;
        this.counterparty = counterparty;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getAmount() {
        return amount;
    }

    public String getSegment() {
        return segment;
    }

    public int getRetries() {
        return retries;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public BatchedTemplateCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTemplateCycleStatus status) {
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

    public boolean canMoveTo(BatchedTemplateCycleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == BatchedTemplateCycleStatus.DRAINING || next == BatchedTemplateCycleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == BatchedTemplateCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedTemplateCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched template cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) updatedAt - (double) retries) * 100.0) / 100.0;
    }

    public BatchedTemplateCycle copy() {
        return new BatchedTemplateCycle(
                code,
                title,
                updatedAt,
                durationMinutes,
                glAccount,
                amount,
                segment,
                retries,
                ownerId,
                counterparty,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
