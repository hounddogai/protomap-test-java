package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A fund notice as the fund team keeps it. */
public final class FundNotice {
    private String code;
    private String label;
    private String timezone;
    private int attempts;
    private final Map<String, String> attributes;
    private final String checksum;
    private final boolean pinned;
    private final int capacity;
    private final String phone;
    private FundNoticeStatus status;

    public FundNotice(
            String code,
            String label,
            String timezone,
            int attempts,
            Map<String, String> attributes,
            String checksum,
            boolean pinned,
            int capacity,
            String phone,
            FundNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.attempts = attempts;
        this.attributes = attributes;
        this.checksum = checksum;
        this.pinned = pinned;
        this.capacity = capacity;
        this.phone = phone;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPhone() {
        return phone;
    }

    public FundNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(FundNoticeStatus status) {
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

    public boolean canMoveTo(FundNoticeStatus next) {
        switch (status) {
            case NEW -> {
                return next == FundNoticeStatus.RUNNING || next == FundNoticeStatus.DONE;
            }
            case QUEUED -> {
                return next == FundNoticeStatus.RUNNING || next == FundNoticeStatus.FAILED;
            }
            case RUNNING -> {
                return next == FundNoticeStatus.DONE;
            }
            case DONE -> {
                return next == FundNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FundNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double weightedLoad() {
        return Math.round(((double) capacity - (double) attempts) * 100.0) / 100.0;
    }

    public FundNotice copy() {
        return new FundNotice(code, label, timezone, attempts, attributes, checksum, pinned, capacity, phone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
