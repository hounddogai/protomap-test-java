package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A provision rule as the provision team keeps it. */
public final class ProvisionRule {
    private String code;
    private final String label;
    private double taxRate;
    private final Map<String, String> attributes;
    private String ledgerCode;
    private final List<String> tags;
    private ProvisionRuleStatus status;

    public ProvisionRule(
            String code,
            String label,
            double taxRate,
            Map<String, String> attributes,
            String ledgerCode,
            List<String> tags,
            ProvisionRuleStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.attributes = attributes;
        this.ledgerCode = ledgerCode;
        this.tags = tags;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public List<String> getTags() {
        return tags;
    }

    public ProvisionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionRuleStatus status) {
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

    public boolean canMoveTo(ProvisionRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == ProvisionRuleStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ProvisionRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double measuredValue() {
        return taxRate;
    }

    public ProvisionRule copy() {
        return new ProvisionRule(code, label, taxRate, attributes, ledgerCode, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
