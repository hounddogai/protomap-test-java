package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;

/** A scenario proposal. Its code is unique within a tenant. */
public final class ScenarioProposal {
    private final String code;
    private final String name;
    private final double discount;
    private int endsAt;
    private final double approvalLimit;
    private final int windowDays;
    private final String title;
    private final int quantity;
    private ScenarioProposalStatus status;

    public ScenarioProposal(
            String code,
            String name,
            double discount,
            int endsAt,
            double approvalLimit,
            int windowDays,
            String title,
            int quantity,
            ScenarioProposalStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.endsAt = endsAt;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.title = title;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public ScenarioProposalStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScenarioProposalStatus.COMPLETED || next == ScenarioProposalStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) windowDays * discount * 100.0) / 100.0;
    }

    public ScenarioProposal copy() {
        return new ScenarioProposal(code, name, discount, endsAt, approvalLimit, windowDays, title, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
