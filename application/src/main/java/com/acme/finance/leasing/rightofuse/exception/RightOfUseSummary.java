package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;

/** The record of a right of use summary and its current status. */
public final class RightOfUseSummary {
    private final String code;
    private String name;
    private final double ratio;
    private String country;
    private final boolean pinned;
    private String label;
    private RightOfUseSummaryStatus status;

    public RightOfUseSummary(
            String code,
            String name,
            double ratio,
            String country,
            boolean pinned,
            String label,
            RightOfUseSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.country = country;
        this.pinned = pinned;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public RightOfUseSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseSummaryStatus status) {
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

    public boolean canMoveTo(RightOfUseSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RightOfUseSummaryStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RightOfUseSummaryStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == RightOfUseSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "right of use summary", code);
    }

    public double measuredValue() {
        return ratio;
    }

    public RightOfUseSummary copy() {
        return new RightOfUseSummary(code, name, ratio, country, pinned, label, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
