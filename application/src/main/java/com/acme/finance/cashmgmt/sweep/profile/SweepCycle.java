package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A sweep cycle as the sweep team keeps it. */
public final class SweepCycle {
    private String code;
    private String title;
    private final Map<String, String> attributes;
    private String locale;
    private final boolean approved;
    private final int limit;
    private final String checksum;
    private int expiresAt;
    private final String segment;
    private final String glAccount;
    private final int startsAt;
    private SweepCycleStatus status;

    public SweepCycle(
            String code,
            String title,
            Map<String, String> attributes,
            String locale,
            boolean approved,
            int limit,
            String checksum,
            int expiresAt,
            String segment,
            String glAccount,
            int startsAt,
            SweepCycleStatus status) {
        this.code = code;
        this.title = title;
        this.attributes = attributes;
        this.locale = locale;
        this.approved = approved;
        this.limit = limit;
        this.checksum = checksum;
        this.expiresAt = expiresAt;
        this.segment = segment;
        this.glAccount = glAccount;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSegment() {
        return segment;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public SweepCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SweepCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SweepCycleStatus.REVOKED || next == SweepCycleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == SweepCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(SweepCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double netValue() {
        return Math.round(((double) startsAt + (double) expiresAt) * 100.0) / 100.0;
    }

    public SweepCycle copy() {
        return new SweepCycle(
                code,
                title,
                attributes,
                locale,
                approved,
                limit,
                checksum,
                expiresAt,
                segment,
                glAccount,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
