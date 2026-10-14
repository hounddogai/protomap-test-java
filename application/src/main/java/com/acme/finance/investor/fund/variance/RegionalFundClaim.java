package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.text.Text;

/** The record of a regional fund claim and its current status. */
public final class RegionalFundClaim {
    private String code;
    private final String title;
    private String segment;
    private final double floorValue;
    private int graceDays;
    private RegionalFundClaimStatus status;

    public RegionalFundClaim(
            String code,
            String title,
            String segment,
            double floorValue,
            int graceDays,
            RegionalFundClaimStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.floorValue = floorValue;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public RegionalFundClaimStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFundClaimStatus status) {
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

    public boolean canMoveTo(RegionalFundClaimStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RegionalFundClaimStatus.RETIRED;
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

    public void moveTo(RegionalFundClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional fund claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) graceDays * floorValue * 100.0) / 100.0;
    }

    public RegionalFundClaim copy() {
        return new RegionalFundClaim(code, title, segment, floorValue, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
