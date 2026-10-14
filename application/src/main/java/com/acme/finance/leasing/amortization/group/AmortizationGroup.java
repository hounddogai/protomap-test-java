package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;

/** A amortization group as the amortization team keeps it. */
public final class AmortizationGroup {
    private String code;
    private String title;
    private final double rate;
    private final String category;
    private final boolean archived;
    private final double ratio;
    private final String region;
    private AmortizationGroupStatus status;

    public AmortizationGroup(
            String code,
            String title,
            double rate,
            String category,
            boolean archived,
            double ratio,
            String region,
            AmortizationGroupStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.category = category;
        this.archived = archived;
        this.ratio = ratio;
        this.region = region;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRatio() {
        return ratio;
    }

    public String getRegion() {
        return region;
    }

    public AmortizationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AmortizationGroupStatus.APPROVED || next == AmortizationGroupStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netVolume() {
        return Math.round((ratio - rate) * 100.0) / 100.0;
    }

    public AmortizationGroup copy() {
        return new AmortizationGroup(code, title, rate, category, archived, ratio, region, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
