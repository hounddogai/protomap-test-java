package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;

/** The record of a pending distribution proposal and its current status. */
public final class PendingDistributionProposal {
    private final String code;
    private final String title;
    private final boolean active;
    private int durationMinutes;
    private int limit;
    private String phone;
    private PendingDistributionProposalStatus status;

    public PendingDistributionProposal(
            String code,
            String title,
            boolean active,
            int durationMinutes,
            int limit,
            String phone,
            PendingDistributionProposalStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.limit = limit;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public PendingDistributionProposalStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDistributionProposalStatus status) {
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

    public boolean canMoveTo(PendingDistributionProposalStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingDistributionProposalStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingDistributionProposalStatus.DRAINING || next == PendingDistributionProposalStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PendingDistributionProposalStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingDistributionProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending distribution proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) durationMinutes - (double) limit) * 100.0) / 100.0;
    }

    public PendingDistributionProposal copy() {
        return new PendingDistributionProposal(code, title, active, durationMinutes, limit, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
