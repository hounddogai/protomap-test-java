package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tax lot allocation, with what the planners need to act on it. */
public final class TaxLotAllocation {
    private final String code;
    private final String name;
    private String summary;
    private final String ledgerCode;
    private final Map<String, String> attributes;
    private final String glAccount;
    private final double score;
    private TaxLotAllocationStatus status;

    public TaxLotAllocation(
            String code,
            String name,
            String summary,
            String ledgerCode,
            Map<String, String> attributes,
            String glAccount,
            double score,
            TaxLotAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.ledgerCode = ledgerCode;
        this.attributes = attributes;
        this.glAccount = glAccount;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getScore() {
        return score;
    }

    public TaxLotAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotAllocationStatus status) {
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

    public boolean canMoveTo(TaxLotAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TaxLotAllocationStatus.PUBLISHED || next == TaxLotAllocationStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TaxLotAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot allocation", code);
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

    public double measuredValue() {
        return score;
    }

    public TaxLotAllocation copy() {
        return new TaxLotAllocation(code, name, summary, ledgerCode, attributes, glAccount, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
