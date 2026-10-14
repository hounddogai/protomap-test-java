package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A regional capital call estimate. Its code is unique within a tenant. */
public final class RegionalCapitalCallEstimate {
    private final String code;
    private String title;
    private String glAccount;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private final int sequence;
    private double cost;
    private final String checksum;
    private final String locale;
    private int createdAt;
    private final String channel;
    private RegionalCapitalCallEstimateStatus status;

    public RegionalCapitalCallEstimate(
            String code,
            String title,
            String glAccount,
            List<String> tags,
            Map<String, String> attributes,
            int sequence,
            double cost,
            String checksum,
            String locale,
            int createdAt,
            String channel,
            RegionalCapitalCallEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.tags = tags;
        this.attributes = attributes;
        this.sequence = sequence;
        this.cost = cost;
        this.checksum = checksum;
        this.locale = locale;
        this.createdAt = createdAt;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getLocale() {
        return locale;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChannel() {
        return channel;
    }

    public RegionalCapitalCallEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCapitalCallEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCapitalCallEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RegionalCapitalCallEstimateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RegionalCapitalCallEstimateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCapitalCallEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional capital call estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional capital call estimate", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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

    public double projectedValue() {
        return Math.round(cost * (double) sequence * 100.0) / 100.0;
    }

    public RegionalCapitalCallEstimate copy() {
        return new RegionalCapitalCallEstimate(
                code,
                title,
                glAccount,
                tags,
                attributes,
                sequence,
                cost,
                checksum,
                locale,
                createdAt,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
