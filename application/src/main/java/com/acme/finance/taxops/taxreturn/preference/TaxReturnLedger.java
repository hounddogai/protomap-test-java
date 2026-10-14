package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tax return ledger as the tax return team keeps it. */
public final class TaxReturnLedger {
    private final String code;
    private String title;
    private String checksum;
    private double minimum;
    private String ownerId;
    private int endsAt;
    private final Map<String, String> attributes;
    private TaxReturnLedgerStatus status;

    public TaxReturnLedger(
            String code,
            String title,
            String checksum,
            double minimum,
            String ownerId,
            int endsAt,
            Map<String, String> attributes,
            TaxReturnLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.minimum = minimum;
        this.ownerId = ownerId;
        this.endsAt = endsAt;
        this.attributes = attributes;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public TaxReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnLedgerStatus status) {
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

    public boolean canMoveTo(TaxReturnLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxReturnLedgerStatus.GRANTED || next == TaxReturnLedgerStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TaxReturnLedgerStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax return ledger", code);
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

    public double projectedExposure() {
        return Math.round((double) endsAt * minimum * 100.0) / 100.0;
    }

    public TaxReturnLedger copy() {
        return new TaxReturnLedger(code, title, checksum, minimum, ownerId, endsAt, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
