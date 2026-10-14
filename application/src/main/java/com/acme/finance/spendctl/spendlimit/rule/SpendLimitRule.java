package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A spend limit rule. Its code is unique within a tenant. */
public final class SpendLimitRule {
    private String code;
    private final String name;
    private String counterparty;
    private int endsAt;
    private String phone;
    private final int createdAt;
    private final String locale;
    private final boolean archived;
    private final int batchSize;
    private final Map<String, String> attributes;
    private int startsAt;
    private SpendLimitRuleStatus status;

    public SpendLimitRule(
            String code,
            String name,
            String counterparty,
            int endsAt,
            String phone,
            int createdAt,
            String locale,
            boolean archived,
            int batchSize,
            Map<String, String> attributes,
            int startsAt,
            SpendLimitRuleStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.endsAt = endsAt;
        this.phone = phone;
        this.createdAt = createdAt;
        this.locale = locale;
        this.archived = archived;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public SpendLimitRuleStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitRuleStatus status) {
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

    public boolean canMoveTo(SpendLimitRuleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == SpendLimitRuleStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == SpendLimitRuleStatus.REOPENED || next == SpendLimitRuleStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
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

    public double netTotal() {
        return Math.round(((double) startsAt - (double) batchSize) * 100.0) / 100.0;
    }

    public SpendLimitRule copy() {
        return new SpendLimitRule(
                code,
                name,
                counterparty,
                endsAt,
                phone,
                createdAt,
                locale,
                archived,
                batchSize,
                attributes,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
