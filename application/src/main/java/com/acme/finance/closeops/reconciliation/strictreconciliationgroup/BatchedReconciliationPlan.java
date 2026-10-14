package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.text.Text;

/** One batched reconciliation plan, with what the planners need to act on it. */
public final class BatchedReconciliationPlan {
    private String code;
    private String title;
    private int createdAt;
    private String source;
    private String category;
    private BatchedReconciliationPlanStatus status;

    public BatchedReconciliationPlan(
            String code,
            String title,
            int createdAt,
            String source,
            String category,
            BatchedReconciliationPlanStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.source = source;
        this.category = category;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BatchedReconciliationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReconciliationPlanStatus status) {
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

    public boolean canMoveTo(BatchedReconciliationPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == BatchedReconciliationPlanStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedReconciliationPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedReconciliationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched reconciliation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched reconciliation plan", code);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public BatchedReconciliationPlan copy() {
        return new BatchedReconciliationPlan(code, title, createdAt, source, category, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
