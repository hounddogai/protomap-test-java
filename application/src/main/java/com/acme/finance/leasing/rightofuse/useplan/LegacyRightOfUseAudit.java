package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy right of use audit. Its code is unique within a tenant. */
public final class LegacyRightOfUseAudit {
    private String code;
    private final String label;
    private String locale;
    private final Map<String, String> attributes;
    private String ownerId;
    private int batchSize;
    private int endsAt;
    private final boolean approved;
    private final double taxRate;
    private final int tenorDays;
    private final String reviewer;
    private LegacyRightOfUseAuditStatus status;

    public LegacyRightOfUseAudit(
            String code,
            String label,
            String locale,
            Map<String, String> attributes,
            String ownerId,
            int batchSize,
            int endsAt,
            boolean approved,
            double taxRate,
            int tenorDays,
            String reviewer,
            LegacyRightOfUseAuditStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.attributes = attributes;
        this.ownerId = ownerId;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
        this.approved = approved;
        this.taxRate = taxRate;
        this.tenorDays = tenorDays;
        this.reviewer = reviewer;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LegacyRightOfUseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRightOfUseAuditStatus status) {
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

    public boolean canMoveTo(LegacyRightOfUseAuditStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == LegacyRightOfUseAuditStatus.REOPENED || next == LegacyRightOfUseAuditStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == LegacyRightOfUseAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyRightOfUseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy right of use audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy right of use audit", code);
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

    public double adjustedTotal() {
        return Math.round((double) batchSize * (double) endsAt * 100.0) / 100.0;
    }

    public LegacyRightOfUseAudit copy() {
        return new LegacyRightOfUseAudit(
                code,
                label,
                locale,
                attributes,
                ownerId,
                batchSize,
                endsAt,
                approved,
                taxRate,
                tenorDays,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
