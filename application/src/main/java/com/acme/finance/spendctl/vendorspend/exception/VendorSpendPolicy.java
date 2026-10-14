package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A vendor spend policy as the vendor spend team keeps it. */
public final class VendorSpendPolicy {
    private final String code;
    private final String title;
    private final String reviewer;
    private final int tenorDays;
    private final List<String> tags;
    private final boolean pinned;
    private int updatedAt;
    private final double weight;
    private final int createdAt;
    private VendorSpendPolicyStatus status;

    public VendorSpendPolicy(
            String code,
            String title,
            String reviewer,
            int tenorDays,
            List<String> tags,
            boolean pinned,
            int updatedAt,
            double weight,
            int createdAt,
            VendorSpendPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.tenorDays = tenorDays;
        this.tags = tags;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.weight = weight;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getWeight() {
        return weight;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public VendorSpendPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendPolicyStatus status) {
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

    public boolean canMoveTo(VendorSpendPolicyStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == VendorSpendPolicyStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == VendorSpendPolicyStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round(((double) createdAt - (double) tenorDays) * 100.0) / 100.0;
    }

    public VendorSpendPolicy copy() {
        return new VendorSpendPolicy(
                code,
                title,
                reviewer,
                tenorDays,
                tags,
                pinned,
                updatedAt,
                weight,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
