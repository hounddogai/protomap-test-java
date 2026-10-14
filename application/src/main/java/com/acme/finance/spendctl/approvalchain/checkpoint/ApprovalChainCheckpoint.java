package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.text.Text;

/** A approval chain checkpoint as the approval chain team keeps it. */
public final class ApprovalChainCheckpoint {
    private final String code;
    private final String name;
    private final String source;
    private String glAccount;
    private double minimum;
    private final int quantity;
    private final String contactEmail;
    private int priority;
    private int startsAt;
    private ApprovalChainCheckpointStatus status;

    public ApprovalChainCheckpoint(
            String code,
            String name,
            String source,
            String glAccount,
            double minimum,
            int quantity,
            String contactEmail,
            int priority,
            int startsAt,
            ApprovalChainCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.priority = priority;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ApprovalChainCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainCheckpointStatus status) {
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

    public boolean canMoveTo(ApprovalChainCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ApprovalChainCheckpointStatus.PUBLISHED || next == ApprovalChainCheckpointStatus.RETIRED;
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

    public void moveTo(ApprovalChainCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "approval chain checkpoint", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) startsAt - minimum) * 100.0) / 100.0;
    }

    public ApprovalChainCheckpoint copy() {
        return new ApprovalChainCheckpoint(
                code,
                name,
                source,
                glAccount,
                minimum,
                quantity,
                contactEmail,
                priority,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
