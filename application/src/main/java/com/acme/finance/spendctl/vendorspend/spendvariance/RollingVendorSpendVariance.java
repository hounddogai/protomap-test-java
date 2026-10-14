package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a rolling vendor spend variance and its current status. */
public final class RollingVendorSpendVariance {
    private final String code;
    private String title;
    private double maximum;
    private final boolean active;
    private int startsAt;
    private String category;
    private final String phone;
    private final double approvalLimit;
    private final String reviewer;
    private final double margin;
    private final Map<String, String> attributes;
    private RollingVendorSpendVarianceStatus status;

    public RollingVendorSpendVariance(
            String code,
            String title,
            double maximum,
            boolean active,
            int startsAt,
            String category,
            String phone,
            double approvalLimit,
            String reviewer,
            double margin,
            Map<String, String> attributes,
            RollingVendorSpendVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.active = active;
        this.startsAt = startsAt;
        this.category = category;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.margin = margin;
        this.attributes = attributes;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public boolean isActive() {
        return active;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RollingVendorSpendVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingVendorSpendVarianceStatus status) {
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

    public boolean canMoveTo(RollingVendorSpendVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingVendorSpendVarianceStatus.REJECTED;
            }
            case APPROVED -> {
                return next == RollingVendorSpendVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RollingVendorSpendVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RollingVendorSpendVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling vendor spend variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedValue() {
        return Math.round((maximum - margin) * 100.0) / 100.0;
    }

    public RollingVendorSpendVariance copy() {
        return new RollingVendorSpendVariance(
                code,
                title,
                maximum,
                active,
                startsAt,
                category,
                phone,
                approvalLimit,
                reviewer,
                margin,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
