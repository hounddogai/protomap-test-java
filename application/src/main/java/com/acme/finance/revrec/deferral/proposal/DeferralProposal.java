package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.text.Text;

/** A deferral proposal as the deferral team keeps it. */
public final class DeferralProposal {
    private String code;
    private final String name;
    private final double exposure;
    private final double floorValue;
    private final int limit;
    private String channel;
    private String ledgerCode;
    private DeferralProposalStatus status;

    public DeferralProposal(
            String code,
            String name,
            double exposure,
            double floorValue,
            int limit,
            String channel,
            String ledgerCode,
            DeferralProposalStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.floorValue = floorValue;
        this.limit = limit;
        this.channel = channel;
        this.ledgerCode = ledgerCode;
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

    public double getExposure() {
        return exposure;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getLimit() {
        return limit;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public DeferralProposalStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralProposalStatus status) {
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

    public boolean canMoveTo(DeferralProposalStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DeferralProposalStatus.CANCELLED;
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

    public void moveTo(DeferralProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round((double) limit * floorValue * 100.0) / 100.0;
    }

    public DeferralProposal copy() {
        return new DeferralProposal(code, name, exposure, floorValue, limit, channel, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
