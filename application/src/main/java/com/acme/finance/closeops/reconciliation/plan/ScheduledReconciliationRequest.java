package com.acme.finance.closeops.reconciliation.plan;

import com.acme.finance.kit.text.Text;

/** A scheduled reconciliation request. Its code is unique within a tenant. */
public final class ScheduledReconciliationRequest {
    private String code;
    private String title;
    private int createdAt;
    private double budget;
    private final String glAccount;
    private String label;
    private ScheduledReconciliationRequestStatus status;

    public ScheduledReconciliationRequest(
            String code,
            String title,
            int createdAt,
            double budget,
            String glAccount,
            String label,
            ScheduledReconciliationRequestStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.budget = budget;
        this.glAccount = glAccount;
        this.label = label;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public ScheduledReconciliationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReconciliationRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledReconciliationRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledReconciliationRequestStatus.IN_REVIEW || next == ScheduledReconciliationRequestStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ScheduledReconciliationRequestStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ScheduledReconciliationRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledReconciliationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled reconciliation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled reconciliation request", code);
    }

    public double adjustedValue() {
        return Math.round((budget - (double) createdAt) * 100.0) / 100.0;
    }

    public ScheduledReconciliationRequest copy() {
        return new ScheduledReconciliationRequest(code, title, createdAt, budget, glAccount, label, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
