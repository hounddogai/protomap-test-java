package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;

/** One default standalone price proposal, with what the planners need to act on it. */
public final class DefaultStandalonePriceProposal {
    private final String code;
    private String label;
    private final String fiscalPeriod;
    private final double ratio;
    private String region;
    private final int bookingDate;
    private final int sequence;
    private int windowDays;
    private final int tenorDays;
    private final double approvalLimit;
    private final double minimum;
    private DefaultStandalonePriceProposalStatus status;

    public DefaultStandalonePriceProposal(
            String code,
            String label,
            String fiscalPeriod,
            double ratio,
            String region,
            int bookingDate,
            int sequence,
            int windowDays,
            int tenorDays,
            double approvalLimit,
            double minimum,
            DefaultStandalonePriceProposalStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.ratio = ratio;
        this.region = region;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.windowDays = windowDays;
        this.tenorDays = tenorDays;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getRatio() {
        return ratio;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public DefaultStandalonePriceProposalStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultStandalonePriceProposalStatus status) {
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

    public boolean canMoveTo(DefaultStandalonePriceProposalStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultStandalonePriceProposalStatus.RESOLVED || next == DefaultStandalonePriceProposalStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DefaultStandalonePriceProposalStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultStandalonePriceProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default standalone price proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default standalone price proposal", code);
    }

    public double weightedLoad() {
        return Math.round((double) windowDays * (double) bookingDate * 100.0) / 100.0;
    }

    public DefaultStandalonePriceProposal copy() {
        return new DefaultStandalonePriceProposal(
                code,
                label,
                fiscalPeriod,
                ratio,
                region,
                bookingDate,
                sequence,
                windowDays,
                tenorDays,
                approvalLimit,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
