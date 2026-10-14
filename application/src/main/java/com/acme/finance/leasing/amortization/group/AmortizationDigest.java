package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One amortization digest, with what the planners need to act on it. */
public final class AmortizationDigest {
    private final String code;
    private final String name;
    private final int sequence;
    private final double discount;
    private final double score;
    private final String currency;
    private final String contactEmail;
    private final int retries;
    private final Map<String, String> attributes;
    private final String reviewer;
    private int version;
    private AmortizationDigestStatus status;

    public AmortizationDigest(
            String code,
            String name,
            int sequence,
            double discount,
            double score,
            String currency,
            String contactEmail,
            int retries,
            Map<String, String> attributes,
            String reviewer,
            int version,
            AmortizationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.discount = discount;
        this.score = score;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.retries = retries;
        this.attributes = attributes;
        this.reviewer = reviewer;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public double getDiscount() {
        return discount;
    }

    public double getScore() {
        return score;
    }

    public String getCurrency() {
        return currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getRetries() {
        return retries;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AmortizationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationDigestStatus status) {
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

    public boolean canMoveTo(AmortizationDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AmortizationDigestStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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
        return Math.round((discount - (double) version) * 100.0) / 100.0;
    }

    public AmortizationDigest copy() {
        return new AmortizationDigest(
                code,
                name,
                sequence,
                discount,
                score,
                currency,
                contactEmail,
                retries,
                attributes,
                reviewer,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
