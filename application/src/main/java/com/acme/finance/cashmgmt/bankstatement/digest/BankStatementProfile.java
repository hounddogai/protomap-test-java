package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One bank statement profile, with what the planners need to act on it. */
public final class BankStatementProfile {
    private final String code;
    private final String title;
    private final int batchSize;
    private final Map<String, String> attributes;
    private final String phone;
    private int startsAt;
    private final double discount;
    private final int retries;
    private BankStatementProfileStatus status;

    public BankStatementProfile(
            String code,
            String title,
            int batchSize,
            Map<String, String> attributes,
            String phone,
            int startsAt,
            double discount,
            int retries,
            BankStatementProfileStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.phone = phone;
        this.startsAt = startsAt;
        this.discount = discount;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getPhone() {
        return phone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRetries() {
        return retries;
    }

    public BankStatementProfileStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementProfileStatus status) {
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

    public boolean canMoveTo(BankStatementProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BankStatementProfileStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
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

    public double effectiveExposure() {
        return Math.round(((double) batchSize - discount) * 100.0) / 100.0;
    }

    public BankStatementProfile copy() {
        return new BankStatementProfile(code, title, batchSize, attributes, phone, startsAt, discount, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
