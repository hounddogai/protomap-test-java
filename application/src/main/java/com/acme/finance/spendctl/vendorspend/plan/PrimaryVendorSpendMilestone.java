package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;

/** A primary vendor spend milestone as the vendor spend team keeps it. */
public final class PrimaryVendorSpendMilestone {
    private String code;
    private String label;
    private int createdAt;
    private String title;
    private String timezone;
    private final double ratio;
    private final int tenorDays;
    private final String currency;
    private final int windowDays;
    private final double amount;
    private int revision;
    private PrimaryVendorSpendMilestoneStatus status;

    public PrimaryVendorSpendMilestone(
            String code,
            String label,
            int createdAt,
            String title,
            String timezone,
            double ratio,
            int tenorDays,
            String currency,
            int windowDays,
            double amount,
            int revision,
            PrimaryVendorSpendMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.title = title;
        this.timezone = timezone;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.currency = currency;
        this.windowDays = windowDays;
        this.amount = amount;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getAmount() {
        return amount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public PrimaryVendorSpendMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryVendorSpendMilestoneStatus status) {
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

    public boolean canMoveTo(PrimaryVendorSpendMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PrimaryVendorSpendMilestoneStatus.APPROVED || next == PrimaryVendorSpendMilestoneStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PrimaryVendorSpendMilestoneStatus.WITHDRAWN;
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

    public void moveTo(PrimaryVendorSpendMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary vendor spend milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round((double) revision * ratio * 100.0) / 100.0;
    }

    public PrimaryVendorSpendMilestone copy() {
        return new PrimaryVendorSpendMilestone(
                code,
                label,
                createdAt,
                title,
                timezone,
                ratio,
                tenorDays,
                currency,
                windowDays,
                amount,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
