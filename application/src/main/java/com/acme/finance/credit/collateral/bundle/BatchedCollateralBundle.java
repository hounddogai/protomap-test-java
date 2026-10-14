package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A batched collateral bundle. Its code is unique within a tenant. */
public final class BatchedCollateralBundle {
    private String code;
    private final String name;
    private String ledgerCode;
    private String label;
    private final Map<String, String> attributes;
    private double score;
    private BatchedCollateralBundleStatus status;

    public BatchedCollateralBundle(
            String code,
            String name,
            String ledgerCode,
            String label,
            Map<String, String> attributes,
            double score,
            BatchedCollateralBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.label = label;
        this.attributes = attributes;
        this.score = score;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public BatchedCollateralBundleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCollateralBundleStatus status) {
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

    public boolean canMoveTo(BatchedCollateralBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(BatchedCollateralBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched collateral bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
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

    public BatchedCollateralBundle copy() {
        return new BatchedCollateralBundle(code, name, ledgerCode, label, attributes, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
