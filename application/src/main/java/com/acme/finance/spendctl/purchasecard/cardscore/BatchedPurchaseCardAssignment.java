package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;

/** One batched purchase card assignment, with what the planners need to act on it. */
public final class BatchedPurchaseCardAssignment {
    private String code;
    private final String title;
    private int valueDate;
    private final int attempts;
    private final String reviewer;
    private String contactEmail;
    private int updatedAt;
    private int limit;
    private BatchedPurchaseCardAssignmentStatus status;

    public BatchedPurchaseCardAssignment(
            String code,
            String title,
            int valueDate,
            int attempts,
            String reviewer,
            String contactEmail,
            int updatedAt,
            int limit,
            BatchedPurchaseCardAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.attempts = attempts;
        this.reviewer = reviewer;
        this.contactEmail = contactEmail;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public BatchedPurchaseCardAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPurchaseCardAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedPurchaseCardAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedPurchaseCardAssignmentStatus.VALIDATED || next == BatchedPurchaseCardAssignmentStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == BatchedPurchaseCardAssignmentStatus.PUBLISHED || next == BatchedPurchaseCardAssignmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedPurchaseCardAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched purchase card assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched purchase card assignment", code);
    }

    public double weightedValue() {
        return Math.round(((double) valueDate + (double) updatedAt) * 100.0) / 100.0;
    }

    public BatchedPurchaseCardAssignment copy() {
        return new BatchedPurchaseCardAssignment(
                code,
                title,
                valueDate,
                attempts,
                reviewer,
                contactEmail,
                updatedAt,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
