package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;

/** One sweep proposal, with what the planners need to act on it. */
public final class SweepProposal {
    private final String code;
    private final String title;
    private final String description;
    private final String notes;
    private final String contactEmail;
    private final double maximum;
    private final double amount;
    private final double ratio;
    private SweepProposalStatus status;

    public SweepProposal(
            String code,
            String title,
            String description,
            String notes,
            String contactEmail,
            double maximum,
            double amount,
            double ratio,
            SweepProposalStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.notes = notes;
        this.contactEmail = contactEmail;
        this.maximum = maximum;
        this.amount = amount;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getNotes() {
        return notes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public double getRatio() {
        return ratio;
    }

    public SweepProposalStatus getStatus() {
        return status;
    }

    public void setStatus(SweepProposalStatus status) {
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

    public boolean canMoveTo(SweepProposalStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SweepProposalStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SweepProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep proposal", code);
    }

    public double projectedVolume() {
        return Math.round((ratio + amount) * 100.0) / 100.0;
    }

    public SweepProposal copy() {
        return new SweepProposal(code, title, description, notes, contactEmail, maximum, amount, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
