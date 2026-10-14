package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One manual commitment record, with what the planners need to act on it. */
public final class ManualCommitmentRecord {
    private String code;
    private final String label;
    private String locale;
    private final Map<String, String> attributes;
    private String category;
    private final double margin;
    private double cost;
    private ManualCommitmentRecordStatus status;

    public ManualCommitmentRecord(
            String code,
            String label,
            String locale,
            Map<String, String> attributes,
            String category,
            double margin,
            double cost,
            ManualCommitmentRecordStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.attributes = attributes;
        this.category = category;
        this.margin = margin;
        this.cost = cost;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getMargin() {
        return margin;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public ManualCommitmentRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCommitmentRecordStatus status) {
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

    public boolean canMoveTo(ManualCommitmentRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ManualCommitmentRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualCommitmentRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual commitment record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double adjustedExposure() {
        return Math.round(margin * cost * 100.0) / 100.0;
    }

    public ManualCommitmentRecord copy() {
        return new ManualCommitmentRecord(code, label, locale, attributes, category, margin, cost, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
