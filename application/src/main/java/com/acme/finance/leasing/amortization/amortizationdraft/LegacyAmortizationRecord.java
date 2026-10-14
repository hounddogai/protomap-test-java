package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A legacy amortization record as the amortization team keeps it. */
public final class LegacyAmortizationRecord {
    private final String code;
    private final String title;
    private String phone;
    private final double approvalLimit;
    private final double exposure;
    private final double score;
    private final Map<String, String> attributes;
    private String description;
    private final boolean visible;
    private final String glAccount;
    private final String reviewer;
    private LegacyAmortizationRecordStatus status;

    public LegacyAmortizationRecord(
            String code,
            String title,
            String phone,
            double approvalLimit,
            double exposure,
            double score,
            Map<String, String> attributes,
            String description,
            boolean visible,
            String glAccount,
            String reviewer,
            LegacyAmortizationRecordStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.score = score;
        this.attributes = attributes;
        this.description = description;
        this.visible = visible;
        this.glAccount = glAccount;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LegacyAmortizationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAmortizationRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAmortizationRecordStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LegacyAmortizationRecordStatus.READY || next == LegacyAmortizationRecordStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyAmortizationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy amortization record %s cannot move from %s to %s", code, status, next));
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

    public double weightedVolume() {
        return Math.round(score * exposure * 100.0) / 100.0;
    }

    public LegacyAmortizationRecord copy() {
        return new LegacyAmortizationRecord(
                code,
                title,
                phone,
                approvalLimit,
                exposure,
                score,
                attributes,
                description,
                visible,
                glAccount,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
