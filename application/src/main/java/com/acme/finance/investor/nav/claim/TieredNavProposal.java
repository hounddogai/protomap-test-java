package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.text.Text;

/** A tiered nav proposal. Its code is unique within a tenant. */
public final class TieredNavProposal {
    private String code;
    private String name;
    private final double approvalLimit;
    private final double ceiling;
    private final String reviewer;
    private int updatedAt;
    private final String phone;
    private final String channel;
    private TieredNavProposalStatus status;

    public TieredNavProposal(
            String code,
            String name,
            double approvalLimit,
            double ceiling,
            String reviewer,
            int updatedAt,
            String phone,
            String channel,
            TieredNavProposalStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
        this.reviewer = reviewer;
        this.updatedAt = updatedAt;
        this.phone = phone;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getChannel() {
        return channel;
    }

    public TieredNavProposalStatus getStatus() {
        return status;
    }

    public void setStatus(TieredNavProposalStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredNavProposalStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredNavProposalStatus.CLOSED;
            }
            case PENDING -> {
                return next == TieredNavProposalStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TieredNavProposalStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == TieredNavProposalStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredNavProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered nav proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered nav proposal", code);
    }

    public double projectedTotal() {
        return Math.round((approvalLimit - ceiling) * 100.0) / 100.0;
    }

    public TieredNavProposal copy() {
        return new TieredNavProposal(code, name, approvalLimit, ceiling, reviewer, updatedAt, phone, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
