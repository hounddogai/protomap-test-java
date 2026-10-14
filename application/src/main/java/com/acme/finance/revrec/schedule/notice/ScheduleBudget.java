package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;

/** One schedule budget, with what the planners need to act on it. */
public final class ScheduleBudget {
    private final String code;
    private final String label;
    private final boolean approved;
    private final String glAccount;
    private final String region;
    private final double maximum;
    private final double score;
    private final String ledgerCode;
    private int revision;
    private ScheduleBudgetStatus status;

    public ScheduleBudget(
            String code,
            String label,
            boolean approved,
            String glAccount,
            String region,
            double maximum,
            double score,
            String ledgerCode,
            int revision,
            ScheduleBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.glAccount = glAccount;
        this.region = region;
        this.maximum = maximum;
        this.score = score;
        this.ledgerCode = ledgerCode;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getRegion() {
        return region;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getScore() {
        return score;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public ScheduleBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleBudgetStatus status) {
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

    public boolean canMoveTo(ScheduleBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(ScheduleBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "schedule budget", code);
    }

    public double netValue() {
        return Math.round((maximum + (double) revision) * 100.0) / 100.0;
    }

    public ScheduleBudget copy() {
        return new ScheduleBudget(
                code,
                label,
                approved,
                glAccount,
                region,
                maximum,
                score,
                ledgerCode,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
