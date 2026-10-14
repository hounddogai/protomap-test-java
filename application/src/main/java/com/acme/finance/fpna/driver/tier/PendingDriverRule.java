package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;

/** A pending driver rule. Its code is unique within a tenant. */
public final class PendingDriverRule {
    private String code;
    private String label;
    private String checksum;
    private final double score;
    private String ownerId;
    private int endsAt;
    private final String country;
    private int windowDays;
    private final String timezone;
    private final String summary;
    private PendingDriverRuleStatus status;

    public PendingDriverRule(
            String code,
            String label,
            String checksum,
            double score,
            String ownerId,
            int endsAt,
            String country,
            int windowDays,
            String timezone,
            String summary,
            PendingDriverRuleStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.score = score;
        this.ownerId = ownerId;
        this.endsAt = endsAt;
        this.country = country;
        this.windowDays = windowDays;
        this.timezone = timezone;
        this.summary = summary;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getScore() {
        return score;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCountry() {
        return country;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getSummary() {
        return summary;
    }

    public PendingDriverRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDriverRuleStatus status) {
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

    public boolean canMoveTo(PendingDriverRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingDriverRuleStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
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

    public void moveTo(PendingDriverRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending driver rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "pending driver rule", code);
    }

    public double projectedLoad() {
        return Math.round((double) windowDays * score * 100.0) / 100.0;
    }

    public PendingDriverRule copy() {
        return new PendingDriverRule(
                code,
                label,
                checksum,
                score,
                ownerId,
                endsAt,
                country,
                windowDays,
                timezone,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
