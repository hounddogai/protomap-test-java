package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.text.Text;

/** A journal milestone as the journal team keeps it. */
public final class JournalMilestone {
    private final String code;
    private final String name;
    private final String description;
    private final double amount;
    private final double approvalLimit;
    private JournalMilestoneStatus status;

    public JournalMilestone(
            String code,
            String name,
            String description,
            double amount,
            double approvalLimit,
            JournalMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public JournalMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(JournalMilestoneStatus status) {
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

    public boolean canMoveTo(JournalMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == JournalMilestoneStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == JournalMilestoneStatus.RETIRED;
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

    public void moveTo(JournalMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round((amount - approvalLimit) * 100.0) / 100.0;
    }

    public JournalMilestone copy() {
        return new JournalMilestone(code, name, description, amount, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
