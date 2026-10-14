package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;

/** One approval chain group, with what the planners need to act on it. */
public final class ApprovalChainGroup {
    private String code;
    private String title;
    private final int attempts;
    private final int limit;
    private final String counterparty;
    private final double rate;
    private String notes;
    private final String category;
    private ApprovalChainGroupStatus status;

    public ApprovalChainGroup(
            String code,
            String title,
            int attempts,
            int limit,
            String counterparty,
            double rate,
            String notes,
            String category,
            ApprovalChainGroupStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.limit = limit;
        this.counterparty = counterparty;
        this.rate = rate;
        this.notes = notes;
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

    public int getAttempts() {
        return attempts;
    }

    public int getLimit() {
        return limit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getRate() {
        return rate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCategory() {
        return category;
    }

    public ApprovalChainGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainGroupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedVolume() {
        return Math.round((rate - (double) limit) * 100.0) / 100.0;
    }

    public ApprovalChainGroup copy() {
        return new ApprovalChainGroup(code, title, attempts, limit, counterparty, rate, notes, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
