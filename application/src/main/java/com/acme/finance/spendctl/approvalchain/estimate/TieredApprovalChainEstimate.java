package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;

/** One tiered approval chain estimate, with what the planners need to act on it. */
public final class TieredApprovalChainEstimate {
    private final String code;
    private String title;
    private int startsAt;
    private double rate;
    private final String phone;
    private final String checksum;
    private TieredApprovalChainEstimateStatus status;

    public TieredApprovalChainEstimate(
            String code,
            String title,
            int startsAt,
            double rate,
            String phone,
            String checksum,
            TieredApprovalChainEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.rate = rate;
        this.phone = phone;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getPhone() {
        return phone;
    }

    public String getChecksum() {
        return checksum;
    }

    public TieredApprovalChainEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(TieredApprovalChainEstimateStatus status) {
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

    public boolean canMoveTo(TieredApprovalChainEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == TieredApprovalChainEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TieredApprovalChainEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered approval chain estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tiered approval chain estimate", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) startsAt - rate) * 100.0) / 100.0;
    }

    public TieredApprovalChainEstimate copy() {
        return new TieredApprovalChainEstimate(code, title, startsAt, rate, phone, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
