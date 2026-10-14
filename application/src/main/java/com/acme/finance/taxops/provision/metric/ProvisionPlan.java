package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One provision plan, with what the planners need to act on it. */
public final class ProvisionPlan {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String counterparty;
    private final boolean archived;
    private final Map<String, String> attributes;
    private final List<String> tags;
    private final String externalRef;
    private final int valueDate;
    private final double interestRate;
    private int version;
    private ProvisionPlanStatus status;

    public ProvisionPlan(
            String code,
            String name,
            double ceiling,
            String counterparty,
            boolean archived,
            Map<String, String> attributes,
            List<String> tags,
            String externalRef,
            int valueDate,
            double interestRate,
            int version,
            ProvisionPlanStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.counterparty = counterparty;
        this.archived = archived;
        this.attributes = attributes;
        this.tags = tags;
        this.externalRef = externalRef;
        this.valueDate = valueDate;
        this.interestRate = interestRate;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public ProvisionPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionPlanStatus status) {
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

    public boolean canMoveTo(ProvisionPlanStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ProvisionPlanStatus.PUBLISHED || next == ProvisionPlanStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ProvisionPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double weightedLoad() {
        return Math.round(((double) valueDate - ceiling) * 100.0) / 100.0;
    }

    public ProvisionPlan copy() {
        return new ProvisionPlan(
                code,
                name,
                ceiling,
                counterparty,
                archived,
                attributes,
                tags,
                externalRef,
                valueDate,
                interestRate,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
