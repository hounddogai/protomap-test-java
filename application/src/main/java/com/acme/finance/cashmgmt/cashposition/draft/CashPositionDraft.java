package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A cash position draft. Its code is unique within a tenant. */
public final class CashPositionDraft {
    private final String code;
    private final String title;
    private final int tenorDays;
    private final double weight;
    private final boolean approved;
    private final String region;
    private final boolean visible;
    private final double taxRate;
    private final double amount;
    private final Map<String, String> attributes;
    private CashPositionDraftStatus status;

    public CashPositionDraft(
            String code,
            String title,
            int tenorDays,
            double weight,
            boolean approved,
            String region,
            boolean visible,
            double taxRate,
            double amount,
            Map<String, String> attributes,
            CashPositionDraftStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.weight = weight;
        this.approved = approved;
        this.region = region;
        this.visible = visible;
        this.taxRate = taxRate;
        this.amount = amount;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getAmount() {
        return amount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public CashPositionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionDraftStatus next) {
        switch (status) {
            case NEW -> {
                return next == CashPositionDraftStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CashPositionDraftStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double netLoad() {
        return Math.round(((double) tenorDays + weight) * 100.0) / 100.0;
    }

    public CashPositionDraft copy() {
        return new CashPositionDraft(
                code,
                title,
                tenorDays,
                weight,
                approved,
                region,
                visible,
                taxRate,
                amount,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
