package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One liquidity notice, with what the planners need to act on it. */
public final class LiquidityNotice {
    private String code;
    private String label;
    private final int durationMinutes;
    private final double budget;
    private String category;
    private int revision;
    private final Map<String, String> attributes;
    private final String checksum;
    private final String glAccount;
    private final String contactEmail;
    private final int attempts;
    private LiquidityNoticeStatus status;

    public LiquidityNotice(
            String code,
            String label,
            int durationMinutes,
            double budget,
            String category,
            int revision,
            Map<String, String> attributes,
            String checksum,
            String glAccount,
            String contactEmail,
            int attempts,
            LiquidityNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.budget = budget;
        this.category = category;
        this.revision = revision;
        this.attributes = attributes;
        this.checksum = checksum;
        this.glAccount = glAccount;
        this.contactEmail = contactEmail;
        this.attempts = attempts;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getBudget() {
        return budget;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getAttempts() {
        return attempts;
    }

    public LiquidityNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityNoticeStatus status) {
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

    public boolean canMoveTo(LiquidityNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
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
                return next == LiquidityNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LiquidityNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "liquidity notice", code);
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

    public double netExposure() {
        return Math.round(((double) attempts - (double) revision) * 100.0) / 100.0;
    }

    public LiquidityNotice copy() {
        return new LiquidityNotice(
                code,
                label,
                durationMinutes,
                budget,
                category,
                revision,
                attributes,
                checksum,
                glAccount,
                contactEmail,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
